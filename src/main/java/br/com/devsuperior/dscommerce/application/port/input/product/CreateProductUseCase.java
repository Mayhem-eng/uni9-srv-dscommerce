package br.com.devsuperior.dscommerce.application.port.input.product;

import br.com.devsuperior.dscommerce.application.domain.Product;

public interface CreateProductUseCase {

    Product createProduct(Product product);
}
