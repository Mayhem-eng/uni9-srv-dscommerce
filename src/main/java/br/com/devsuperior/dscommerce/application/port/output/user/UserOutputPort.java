package br.com.devsuperior.dscommerce.application.port.output.user;

import br.com.devsuperior.dscommerce.application.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserOutputPort {

    User salvarUser(User user);
    Optional<User> findById(Long id);
    Optional<User> findByEmailAndPassword(String email, String password);
    Boolean existsByEmail(String email);
    Boolean existsByPhone(String phone);
    User atualizarUser(User user);

    List<User> findAllUsers();

    Optional<User> findByEmail(String email);
}
