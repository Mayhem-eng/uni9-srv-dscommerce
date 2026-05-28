package br.com.devsuperior.dscommerce.application.port.input.user;

import br.com.devsuperior.dscommerce.application.domain.User;

import java.util.Optional;

public interface FindByEmailUseCase {

    User findByEmailAndPassword(String email, String password);

}
