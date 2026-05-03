package br.com.devsuperior.dscommerce.application.port.input.user;

import br.com.devsuperior.dscommerce.application.domain.User;

public interface CreateUserUseCase {

    User create(User user);
}
