package br.com.devsuperior.dscommerce.adapter.input.dto.productDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductUpdateRequestDto(
        @Null Long id,

        String name,

        Double price,

        String description,

        String imgUrl,

        String category,

        @PositiveOrZero(message = "Quantidade nao pode ser negativa") Integer quantity) {
}
