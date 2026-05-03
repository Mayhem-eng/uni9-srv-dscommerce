package br.com.devsuperior.dscommerce.application.port.input.category;

import br.com.devsuperior.dscommerce.application.domain.Category;

public interface FindByIdCategoryUseCase {

    Category findById(Long id);
}
