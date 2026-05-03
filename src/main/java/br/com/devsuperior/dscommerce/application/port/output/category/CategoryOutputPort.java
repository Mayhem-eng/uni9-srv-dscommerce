package br.com.devsuperior.dscommerce.application.port.output.category;

import br.com.devsuperior.dscommerce.application.domain.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryOutputPort {

    Category criarCategoria(Category category);
    Optional<Category> buscarPorNome(String name);
    Optional<Category> findById(Long id);
    void delete(Long id);
    List<Category> findAll();
    Boolean existsById(Long id);
    Category updateCategory(Category category);
}
