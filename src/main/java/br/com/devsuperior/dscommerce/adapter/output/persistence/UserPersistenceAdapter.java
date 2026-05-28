package br.com.devsuperior.dscommerce.adapter.output.persistence;

import br.com.devsuperior.dscommerce.adapter.input.mapper.UserMapper.UserMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.UserEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.UserJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.domain.enums.Role;
import br.com.devsuperior.dscommerce.application.port.output.user.UserOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@RequiredArgsConstructor
@Component
public class UserPersistenceAdapter implements UserOutputPort, UserDetailsService {


    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;


    @Transactional
    @Override
    public User salvarUser(User user) {

        UserEntity userEntity =  userMapper.CreateUserToDomainFromEntity(user);

        userEntity.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userEntity.setRole(Set.of(Role.USER));

        UserEntity savedUser = userJpaRepository.save(userEntity);

        return userMapper.toEntityFromDomain(savedUser);


    }

    @Override
    public Optional<User> findById(Long id) {
        UserEntity userEntity = userJpaRepository.findById(id).orElse(null);

        return Optional
                .ofNullable(userMapper.toEntityFromDomain(userEntity));
    }

    @Override
    public Optional<User> findByEmailAndPassword(String email, String password) {
        UserEntity userEntity = userJpaRepository.findByEmail(email).orElse(null);

        if(!userEntity.isLoginCorrect(password, bCryptPasswordEncoder)){
            throw new BadCredentialsException("Invalid email or password");
        };

        return Optional
                .ofNullable(userMapper.toEntityFromDomain(userEntity));
    }

    @Override
    public Boolean existsByEmail(String email) {

        if(email == null) {
            return false;
        }

        return userJpaRepository.existsByEmail(email);

    }

    @Override
    public Boolean existsByPhone(String phone) {

        if(phone == null) {
            return false;
        }

        return userJpaRepository.existsByPhone(phone);
    }

    @Transactional
    @Override
    public User atualizarUser(User user) {

        UserEntity userEntity = new UserEntity();
        userMapper.updateEntityUserFromDomain(user, userEntity);

        userJpaRepository.save(userEntity);

        return userMapper.toEntityFromDomain(userEntity);

    }

    @Override
    public List<User> findAllUsers() {

        List<UserEntity> usersEntities = userJpaRepository.findAll();

        return userMapper.toListEntityFromListDomain(usersEntities);


    }

    @Override
    public Optional<User> findByEmail(String email) {

        UserEntity userEntity = userJpaRepository.findByEmail(email).orElse(null);

        return Optional
                .ofNullable(userMapper.toEntityFromDomain(userEntity));

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userJpaRepository.findByEmail(username).orElseThrow(() ->
                new UsernameNotFoundException(username));
    }
}
