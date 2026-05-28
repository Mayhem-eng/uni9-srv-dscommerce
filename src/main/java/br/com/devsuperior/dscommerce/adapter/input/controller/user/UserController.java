package br.com.devsuperior.dscommerce.adapter.input.controller.user;

import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserUpdateRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.mapper.UserMapper.UserMapper;
import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.port.input.user.CreateUserUseCase;
import br.com.devsuperior.dscommerce.application.port.input.user.FindAllUserUseCase;
import br.com.devsuperior.dscommerce.application.port.input.user.UpdateUserUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/user")
public class UserController implements SwaggerUser{

    private final CreateUserUseCase  createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final FindAllUserUseCase findAllUserUseCase;
    private final UserMapper userMapper;


    @PostMapping(path = "/create")
    public ResponseEntity<UserResponseDto> createUser(@RequestBody @Valid UserRequestDto userRequestDto) {

        User user = userMapper.toRequestFromDomain(userRequestDto);

        User userCreated = createUserUseCase.create(user);

        UserResponseDto response = userMapper.toDomainFromResponseDto(userCreated);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@RequestHeader(value = "Authorization") String authorization,
                                                      @PathVariable(name = "id") Long id, @RequestBody UserUpdateRequestDto userRequestDto) {

        User user = new User();
        userMapper.updateusertoRequestFromDomain(id, userRequestDto, user);

        User userUpdated = updateUserUseCase.updateUser(id, user);

        UserResponseDto response = userMapper.toDomainFromResponseDto(userUpdated);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_AUTHORITY_ADMIN')")
    public ResponseEntity<List<UserResponseDto>> findAllUser(@RequestHeader(value = "Authorization") String authorization) {

        List<User> users = findAllUserUseCase.findAll();

        List<UserResponseDto> userResponseDtoList = userMapper.toListDomainFromListResponseDto(users);

        return ResponseEntity.status(HttpStatus.OK).body(userResponseDtoList);

    }



}
