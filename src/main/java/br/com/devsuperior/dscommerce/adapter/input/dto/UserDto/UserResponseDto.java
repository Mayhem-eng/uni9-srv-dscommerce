package br.com.devsuperior.dscommerce.adapter.input.dto.UserDto;

import br.com.devsuperior.dscommerce.application.domain.User;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record UserResponseDto(Long id, String name, String email, String phone,
                              @JsonFormat(pattern = "dd/MM/yyyy", shape = JsonFormat.Shape.STRING) LocalDate birthDate) {

    public UserResponseDto(User user){
        this(user.getId(), user.getName(), user.getEmail(), user.getPhone(), user.getBirthDate());
    }
}
