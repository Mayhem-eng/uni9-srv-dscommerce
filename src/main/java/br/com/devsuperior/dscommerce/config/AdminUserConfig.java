package br.com.devsuperior.dscommerce.config;

import br.com.devsuperior.dscommerce.adapter.output.Entity.UserEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.UserJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.domain.enums.Role;
import br.com.devsuperior.dscommerce.application.port.input.user.CreateUserUseCase;
import br.com.devsuperior.dscommerce.application.port.input.user.FindByEmailUseCase;
import br.com.devsuperior.dscommerce.application.port.output.user.UserOutputPort;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RequiredArgsConstructor
@Configuration
public class AdminUserConfig implements CommandLineRunner {

    Logger LOGGER = LoggerFactory.getLogger(AdminUserConfig.class);

    private final UserOutputPort userOutputPort;

    private final UserJpaRepository userJpaRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        Optional<User> userAdmin = userOutputPort.findByEmail("admin@gmail.com");

        userAdmin.ifPresentOrElse(
                user -> {
                    LOGGER.warn("admin ja existe");
                },
                () -> {
                    User user =  new User();
                    user.setName("admin");
                    user.setEmail("admin@gmail.com");
                    user.setBirthDate(LocalDate.parse("2000-01-01"));
                    user.setPhone("11123456789");
                    user.setRole(Set.of(Role.ADMIN, Role.USER));
                    user.setPassword(passwordEncoder.encode("admin"));

                    UserEntity userEntity = new UserEntity(null, user.getName(), user.getEmail(), user.getPhone(), user.getBirthDate(), user.getPassword(), user.getRole());

                    userJpaRepository.save(userEntity);
                }
        );





    }
}
