package br.com.devsuperior.dscommerce.adapter.output.persistence;

import br.com.devsuperior.dscommerce.adapter.input.mapper.category.CategoryMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.CategoryEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.CategoryJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.port.output.product.CategoryOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RequiredArgsConstructor
@Component
public class CategoryPersistenceAdapter implements CategoryOutputPort {

    private final CategoryJpaRepository categoryJpaRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public Category criarCategoria(Category category) {
        CategoryEntity categoryEntity = categoryJpaRepository
                .save(categoryMapper.fromCategoryToCategoryEntity(category));

        return categoryMapper.fromCategoryEntityToCategory(categoryEntity);
    }

    @Override
    public Optional<Category> buscarPorNome(String name) {

        return categoryJpaRepository
                .findByName(name)
                .map(categoryMapper::fromCategoryEntityToCategory);

    }

    @Override
    public List<Category> findAllByNameIn(Set<String> names) {

        if(names == null || names.isEmpty()){
            return Collections.emptyList();
        }

        List<CategoryEntity> categoriasEncontradas = categoryJpaRepository.buscarCategoriasPorNomes(names);

        return categoryMapper.fromCategoryEntitiesToCategorys(categoriasEncontradas);

    }
}
