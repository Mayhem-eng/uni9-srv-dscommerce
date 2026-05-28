package br.com.devsuperior.dscommerce.adapter.input.dto.UserDto;

import br.com.devsuperior.dscommerce.application.domain.enums.Role;
import jakarta.validation.constraints.Null;

import java.time.LocalDate;
import java.util.Set;

public record UserUpdateRequestDto(
        @Null(message = "O campo ID é configurado automaticamente, portanto deve ser null") Long id,
        String name,
        String email,
        String phone,
        LocalDate birthDate,
        String password,
        @Null(message = "Role ja definida, portanto deve ser null") Set<Role> role) {
}
