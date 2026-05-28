package br.com.devsuperior.dscommerce.application.usecase;

import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.domain.exception.DuplicateUserException;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundUserException;
import br.com.devsuperior.dscommerce.application.port.input.user.CreateUserUseCase;
import br.com.devsuperior.dscommerce.application.port.input.user.FindAllUserUseCase;
import br.com.devsuperior.dscommerce.application.port.input.user.FindByEmailUseCase;
import br.com.devsuperior.dscommerce.application.port.input.user.UpdateUserUseCase;
import br.com.devsuperior.dscommerce.application.port.output.user.UserOutputPort;
import org.springframework.security.authentication.BadCredentialsException;

import java.util.List;
import java.util.Optional;

public class UserService implements CreateUserUseCase, UpdateUserUseCase, FindByEmailUseCase, FindAllUserUseCase {

    private final UserOutputPort userOutputPort;

    public UserService(UserOutputPort userOutputPort) {
        this.userOutputPort = userOutputPort;
    }

    @Override
    public User create(User user) {


        if(userOutputPort.existsByEmail(user.getEmail())){
            throw new DuplicateUserException("Email já cadastrado");
        }

        if(userOutputPort.existsByPhone(user.getPhone())){
            throw new DuplicateUserException("Phone ja cadastrado");
        }


        return userOutputPort.salvarUser(user);

    }

    @Override
    public User updateUser(Long id, User user) {

        User actualUser = userOutputPort.findById(id).orElseThrow(
                () -> new NotFoundUserException("User nao encontrado")
        );

        if( !actualUser.getEmail().equals(user.getEmail()) && userOutputPort.existsByEmail(user.getEmail()) ){
            throw new DuplicateUserException("O email informado já cadastrado");
        }

        actualUser.updateUser(user);

        return userOutputPort.atualizarUser(actualUser);

    }

    @Override
    public User findByEmailAndPassword(String email, String password) {

        if(email == null || password == null){
            throw new IllegalArgumentException("Email e/ou senha nao pode ser nulo.");
        }

        User user = userOutputPort.findByEmailAndPassword(email, password).orElseThrow(
                () -> new BadCredentialsException("Credenciais Incorretas")
        );

        return user;

    }

    @Override
    public List<User> findAll() {

        List<User> allUsers = userOutputPort.findAllUsers();

        if(allUsers.isEmpty()){
            throw new NotFoundUserException("Náo ha usuarios cadastrados");
        }

        return allUsers;
    }
}
