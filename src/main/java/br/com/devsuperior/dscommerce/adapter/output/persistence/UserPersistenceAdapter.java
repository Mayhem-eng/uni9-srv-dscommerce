package br.com.devsuperior.dscommerce.adapter.output.persistence;

import br.com.devsuperior.dscommerce.adapter.input.mapper.UserMapper.UserMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.UserEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.UserJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.port.output.user.UserOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@RequiredArgsConstructor
@Component
public class UserPersistenceAdapter implements UserOutputPort {


    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    @Override
    public User salvarUser(User user) {

        UserEntity userEntity =  userMapper.toDomainFromEntity(user);

        UserEntity  savedUser = userJpaRepository.save(userEntity);

        return userMapper.toEntityFromDomain(savedUser);


    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<User> findByName(String name) {
        return Optional.empty();
    }

    @Override
    public Boolean existsByEmail(String email) {

        if(email == null) {
            return false;
        }

        return userJpaRepository.existsByEmail(email);

    }
}
