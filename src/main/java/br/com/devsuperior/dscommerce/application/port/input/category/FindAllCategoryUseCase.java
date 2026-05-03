package br.com.devsuperior.dscommerce.application.port.input.category;

import br.com.devsuperior.dscommerce.application.domain.Category;

import java.util.List;

public interface FindAllCategoryUseCase {

    List<Category> findAll();
}
