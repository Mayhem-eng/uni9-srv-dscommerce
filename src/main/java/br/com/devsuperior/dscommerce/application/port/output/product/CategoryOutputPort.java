package br.com.devsuperior.dscommerce.application.port.output.product;

import br.com.devsuperior.dscommerce.application.domain.Category;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CategoryOutputPort {

    Category criarCategoria(Category category);
    Optional<Category> buscarPorNome(String name);
//    Optional<Category> findById(Long id);
//    Category delete(Long id);
    List<Category> findAllByNameIn(Set<String> names);
}
