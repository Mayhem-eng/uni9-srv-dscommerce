package br.com.devsuperior.dscommerce.adapter.output.cache;

import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.*;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Component
public class RedisCache {

    private final Logger LOGGER = LoggerFactory.getLogger(RedisCache.class);

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public void cacheValueIfAbstent(String key, Object value, LocalTime expiration) {

        try {
            DayOfWeek dayOfWeek = DayOfWeek.FRIDAY;
            Boolean isSet;

            if(expiration != null){

                LocalDateTime now = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
                LocalDateTime nextExpiration = now.toLocalDate().atTime(expiration);

                Duration ttl = Duration.between(now, nextExpiration);
                LOGGER.info("TTL calculado para a chave: {} | expira em: {} | TLL: {} minutos", key, nextExpiration, ttl.toMinutes());

                isSet = RedisUtils.tentativaDeExecucao(() ->
                        redisTemplate.opsForValue().setIfAbsent(key, value, ttl), "Salvar cache com TTL");
            }
            else{
                isSet = RedisUtils.tentativaDeExecucao(() ->
                        redisTemplate.opsForValue().setIfAbsent(key, value, 1L, TimeUnit.DAYS), "Salvar cache com TTL padrao de 24H");
            }

            if(isSet != null && isSet){
                LOGGER.info("Valor armazenado para a chave: {}", key);
            }
            else{
                LOGGER.info("Chave ja existe no cache, nao foi armazenado");
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao armazenar cache para a chave: {}", key);
            throw new RedisConnectionFailureException("Erro ao armazenar cache para a chave: " + key);
        }

    }

    public List<ProductEntity> find(String key) {

        Object result;

        try {
            result = redisTemplate.opsForValue().get(key);
        }catch (Exception e){
            throw new RedisConnectionFailureException("Erro ao buscar cache para a chave: " + key, e);

        }

        LOGGER.info("Retornando resultado para a chave: {}", key);

        if(result != null){
            try {
                return objectMapper.convertValue(result, new TypeReference<>() {
                });

            } catch (IllegalArgumentException e) {

                LOGGER.error("Erro ao converter a lista do cache da chave {} para List<ProductEntity>.", key, e);
                return null;
            }
        }
        LOGGER.warn("Cache nao encontrada para a chave: {}", key);
        return null;

    }

}
