package br.com.devsuperior.dscommerce.adapter.input.controller.user;

import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.mapper.UserMapper.UserMapper;
import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.port.input.user.CreateUserUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/user")
public class UserController {

    private final CreateUserUseCase  createUserUseCase;
    private final UserMapper userMapper;


    @PostMapping(path = "/create")
    public ResponseEntity<UserResponseDto> createUser(@RequestBody @Valid UserRequestDto userRequestDto) {

        User user = userMapper.toRequestFromDomain(userRequestDto);

        User userCreated = createUserUseCase.create(user);

        UserResponseDto response = userMapper.toDomainFromResponseDto(userCreated);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

}
