package br.com.devsuperior.dscommerce.adapter.input.dto.UserDto;

import br.com.devsuperior.dscommerce.application.domain.User;
import br.com.devsuperior.dscommerce.application.domain.enums.Role;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.util.Set;

public record UserRequestDto(
        @Null(message = "O campo ID é gerado automaticamente, portanto deve ser null") Long id,
        @NotBlank(message = "name nao pode ser nulo") String name,

        @Email(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "E-mail inválido")
        @NotBlank(message = "email nao pode ser nulo") String email,

        @NotBlank(message = "phone nao pode ser nulo") String phone,

        @JsonFormat(pattern = "dd/MM/yyyy", shape = JsonFormat.Shape.STRING) LocalDate birthDate,

        @NotBlank(message = "senha nao pode ser nula")
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*(),.?\":{}|<>]).{8,72}$",
                message = "A senha deve ter entre 8 e 72 caracteres incluindo letras maiúsculas, minúsculas e caracteres especiais.") String password,

        @Null(message = "Role ja definida, portanto deve ser null") Set<Role> role) {


    public UserRequestDto(User user){
        this(user.getId(), user.getName(), user.getEmail(), user.getPhone(), user.getBirthDate(), user.getPassword(), user.getRole());
    }
}
