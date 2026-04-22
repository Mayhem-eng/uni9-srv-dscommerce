package br.com.devsuperior.dscommerce.application.usecase;

import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.domain.exception.DuplicateCategoryNameException;
import br.com.devsuperior.dscommerce.application.port.input.category.CreateCategoryUseCase;
import br.com.devsuperior.dscommerce.application.port.output.product.CategoryOutputPort;

public class CategoryService implements CreateCategoryUseCase {

    private final CategoryOutputPort categoryOutputPort;

    public CategoryService(CategoryOutputPort categoryOutputPort) {
        this.categoryOutputPort = categoryOutputPort;
    }

    @Override
    public Category createCategory(Category category) {

        if(categoryOutputPort.buscarPorNome(category.getName()).isPresent()) {
            throw new DuplicateCategoryNameException("O produto " + category.getName() + " ja esta cadastrado");
        }

        if(category.getName() == null || category.getName().isBlank()){
            throw new IllegalArgumentException("Categoria nao pode ser nulo ou vazia");
        }

        return categoryOutputPort.criarCategoria(category);


    }
}
