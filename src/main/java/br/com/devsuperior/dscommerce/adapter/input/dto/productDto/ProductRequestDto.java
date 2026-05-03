package br.com.devsuperior.dscommerce.adapter.input.dto.productDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public record ProductRequestDto(

        Long id,

        @NotEmpty(message = "Name nao pode ser vazio") String name,

        @Min(value = 1, message = "Preco nao pode ser menor que zero") Double price,

        @NotEmpty(message = "Descricao nao pode ser vazia") String description,

        @NotEmpty(message = "Imagem nao pode ser vazia") String imgUrl,

        @NotEmpty(message = "Categoria nao pode ser vazia") String category) {
}
