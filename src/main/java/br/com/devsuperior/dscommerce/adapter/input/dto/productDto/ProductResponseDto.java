package br.com.devsuperior.dscommerce.adapter.input.dto.productDto;

public record ProductResponseDto(Long id, String name, String description, Double price, String imgUrl, String category, Integer quantity) {
}
