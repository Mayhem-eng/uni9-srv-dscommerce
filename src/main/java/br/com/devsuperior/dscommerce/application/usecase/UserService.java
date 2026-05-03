package br.com.devsuperior.dscommerce.application.usecase;

import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.port.input.user.CreateUserUseCase;
import br.com.devsuperior.dscommerce.application.port.output.user.UserOutputPort;

public class UserService implements CreateUserUseCase {

    private final UserOutputPort userOutputPort;

    public UserService(UserOutputPort userOutputPort) {
        this.userOutputPort = userOutputPort;
    }

    @Override
    public User create(User user) {

        if(user == null) {
            throw new NullPointerException("user é nulo");
        }

        if(userOutputPort.existsByEmail(user.getEmail())){
            throw new IllegalArgumentException("Email já cadastrado");
        }

        return userOutputPort.salvarUser(user);

    }
}
