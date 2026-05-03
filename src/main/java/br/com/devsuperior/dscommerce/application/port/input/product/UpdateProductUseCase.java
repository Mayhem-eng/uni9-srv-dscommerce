package br.com.devsuperior.dscommerce.application.port.input.product;

import br.com.devsuperior.dscommerce.application.domain.Product;

public interface UpdateProductUseCase {

    Product updateProduct(Long id, Product product);
}
