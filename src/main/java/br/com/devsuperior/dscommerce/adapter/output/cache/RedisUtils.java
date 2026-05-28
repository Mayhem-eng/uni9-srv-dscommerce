package br.com.devsuperior.dscommerce.adapter.output.cache;

import io.lettuce.core.RedisConnectionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

public class RedisUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(RedisUtils.class);

    public static <T> T tentativaDeExecucao(Supplier<T> action, String operacao) {

        int tentativaMaxima = 3;

        for(int tentativa = 0; tentativa < tentativaMaxima; tentativa++) {

            try{

                return action.get();

            }catch (RedisConnectionException e){
                LOGGER.warn("Falha Redis ao {} (tentativa {}/{}",
                        operacao, tentativa, tentativaMaxima);

                if(tentativa == tentativaMaxima) {
                    LOGGER.error("Redis indisponivel apos {} tentativas. Execucao seguira ao fluxo normal",  tentativaMaxima);
                    return null;
                }

                try{
                    Thread.sleep(200);

                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    return null;
                }

            }

        }

        return null;

    }

}
