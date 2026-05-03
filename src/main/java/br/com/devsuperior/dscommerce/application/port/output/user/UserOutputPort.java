package br.com.devsuperior.dscommerce.application.port.output.user;

import br.com.devsuperior.dscommerce.application.domain.User;

import java.util.Optional;

public interface UserOutputPort {

    User salvarUser(User user);
    Optional<User> findById(Long id);
    Optional<User> findByName(String name);
    Boolean existsByEmail(String email);



}
