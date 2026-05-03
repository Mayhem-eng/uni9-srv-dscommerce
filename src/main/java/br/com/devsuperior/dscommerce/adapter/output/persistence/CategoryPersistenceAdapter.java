package br.com.devsuperior.dscommerce.adapter.output.persistence;

import br.com.devsuperior.dscommerce.adapter.input.mapper.category.CategoryMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.CategoryEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.CategoryJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.port.output.category.CategoryOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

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

        return categoryJpaRepository.findByName(name).map(categoryMapper::fromCategoryEntityToCategory);

    }

    @Override
    public Optional<Category> findById(Long id) {

        return categoryJpaRepository.findById(id).map(categoryMapper::fromCategoryEntityToCategory);

    }

    @Override
    public void delete(Long id) {

        categoryJpaRepository.deleteById(id);

    }

    @Override
    public List<Category> findAll() {

        List<CategoryEntity> categoryEntities = categoryJpaRepository.findAll();

        return categoryMapper.fromCategoryEntitiesToCategorys(categoryEntities);

    }

    @Override
    public Boolean existsById(Long id) {

        return categoryJpaRepository.existsById(id);

    }

    @Override
    public Category updateCategory(Category category) {

        CategoryEntity categoryEntity = new CategoryEntity();

         categoryMapper.updateEntityFromDomain(category, categoryEntity);

         Category updatedCategory = categoryMapper.fromCategoryEntityToCategory(categoryJpaRepository.save(categoryEntity));

         return updatedCategory;
    }


}
