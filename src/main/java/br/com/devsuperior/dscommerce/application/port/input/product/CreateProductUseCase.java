package br.com.devsuperior.dscommerce.application.port.input.product;

import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.domain.Product;

import java.util.List;

public interface CreateProductUseCase {

    Product createProduct(Product product, List<Category> categories);
}
