package br.com.devsuperior.dscommerce.application.port.input.user;

import br.com.devsuperior.dscommerce.application.domain.User;

public interface UpdateUserUseCase {

    User updateUser(Long id, User user);
}
