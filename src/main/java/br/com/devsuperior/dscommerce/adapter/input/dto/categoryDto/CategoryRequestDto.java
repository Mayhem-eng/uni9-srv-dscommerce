package br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;

public record CategoryRequestDto(
        @Null Long id,
        @NotBlank(message = "A categoria nao pode ser nula ou vazia") String name) {
}
