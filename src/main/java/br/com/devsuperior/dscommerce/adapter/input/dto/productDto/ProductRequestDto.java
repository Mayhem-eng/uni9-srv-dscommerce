package br.com.devsuperior.dscommerce.adapter.input.dto.productDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;

public record ProductRequestDto(

        @Null Long id,

        @NotBlank(message = "Name nao pode ser vazio") String name,

        @Min(value = 1, message = "Preco nao pode ser menor que zero") Double price,

        @NotBlank(message = "Descricao nao pode ser vazia") String description,

        @NotBlank(message = "Imagem nao pode ser vazia") String imgUrl,

        @NotBlank(message = "Categoria nao pode ser vazia") String category,

        @NotNull(message = "Quantidade nao pode ser vazia") @Min(value = 1, message = "Quantidade deve ter valor minimo 1") Integer quantity) {
}
