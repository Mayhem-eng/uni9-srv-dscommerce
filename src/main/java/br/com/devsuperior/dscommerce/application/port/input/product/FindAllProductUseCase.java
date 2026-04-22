package br.com.devsuperior.dscommerce.application.port.input.product;

import br.com.devsuperior.dscommerce.application.domain.Product;

import java.util.List;

public interface FindAllProductUseCase {

    List<Product> findAll();
}
