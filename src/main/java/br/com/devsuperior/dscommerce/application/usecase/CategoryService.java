package br.com.devsuperior.dscommerce.application.usecase;

import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.domain.exception.DuplicateCategoryNameException;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundCategoryException;
import br.com.devsuperior.dscommerce.application.port.input.category.*;
import br.com.devsuperior.dscommerce.application.port.output.category.CategoryOutputPort;

import java.util.List;

public class CategoryService implements CreateCategoryUseCase, FindByIdCategoryUseCase, FindAllCategoryUseCase, UpdateCategoryUseCase, DeleteCategoryUseCase {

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

    @Override
    public Category findById(Long id) {

        if(id == null) {
            throw new IllegalArgumentException("Id nao pode ser nulo.");
        }

        Category category = categoryOutputPort.findById(id).orElseThrow(
                () -> new NotFoundCategoryException("Categoria nao encontrada")
        );

        return category;


    }

    @Override
    public List<Category> findAll() {

        List<Category> categories = categoryOutputPort.findAll();

        if(categories.isEmpty()) {
            throw new NotFoundCategoryException("Nao ha categorias encontradas");
        }

        return categories;

    }

    @Override
    public Category updateCategory(Long id, Category newCategory) {

        if(id == null) {
            throw new IllegalArgumentException("Id nao pode ser nulo.");
        }
        if(newCategory ==  null) {
            throw new IllegalArgumentException("Categoria nao pode ser nula.");
        }


        Category category = categoryOutputPort.findById(id).orElseThrow(
                () -> new NotFoundCategoryException("Categoria nao encontrada")
        );

        newCategory.setId(category.getId());

        return categoryOutputPort.updateCategory(newCategory);


    }

    @Override
    public Boolean deleteCategory(Long id) {

        if(id == null) {
            throw new IllegalArgumentException("Id nao pode ser nulo.");
        }

        if(categoryOutputPort.existsById(id)) {
            categoryOutputPort.delete(id);
            return true;
        }

        throw new NotFoundCategoryException("Id nao encontrado");

    }
}
