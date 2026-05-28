package br.com.devsuperior.dscommerce.application.port.input.user;

import br.com.devsuperior.dscommerce.application.domain.User;

import java.util.List;

public interface FindAllUserUseCase {

    List<User> findAll();
}
