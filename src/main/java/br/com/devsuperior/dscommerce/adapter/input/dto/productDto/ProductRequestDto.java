package br.com.devsuperior.dscommerce.adapter.input.dto.productDto;

import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryRequestDto;
import br.com.devsuperior.dscommerce.adapter.output.Entity.CategoryEntity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record ProductRequestDto(

        Long id,

        @NotEmpty(message = "Name nao pode ser vazio") String name,

        @Min(value = 1, message = "Preco nao pode ser menor que zero") Double price,

        @NotEmpty(message = "Descricao nao pode ser vazia") String description,

        @NotEmpty(message = "Imagem nao pode ser vazia") String imgUrl,

        @NotEmpty(message = "Categoria nao pode ser vazia") List<String> categories) {
}
