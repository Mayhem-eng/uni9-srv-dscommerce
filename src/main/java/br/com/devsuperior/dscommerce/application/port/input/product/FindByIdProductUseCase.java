package br.com.devsuperior.dscommerce.application.port.input.product;

import br.com.devsuperior.dscommerce.application.domain.Product;

public interface FindByIdProductUseCase {

    Product findById(Long id);

}
