package br.com.devsuperior.dscommerce.application.port.input.category;

import br.com.devsuperior.dscommerce.application.domain.Category;

public interface UpdateCategoryUseCase {

    Category updateCategory(Long id, Category category);
}
