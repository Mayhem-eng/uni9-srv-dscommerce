package br.com.devsuperior.dscommerce.adapter.input.mapper.category;

import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryResponseDto;
import br.com.devsuperior.dscommerce.adapter.output.Entity.CategoryEntity;
import br.com.devsuperior.dscommerce.application.domain.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    Category fromRequestToCategory(CategoryRequestDto requestDto);

    CategoryResponseDto fromCategoryToResponseDto(Category category);

    Category fromCategoryEntityToCategory(CategoryEntity categoryEntity);

    CategoryEntity fromCategoryToCategoryEntity(Category category);

    void updateEntityFromDomain(Category category, @MappingTarget CategoryEntity  categoryEntity);

    List<CategoryResponseDto> fromCategoryToCategoryrResponse(List<Category> category);

    List<Category> fromCategoryEntitiesToCategorys(List<CategoryEntity> categoryEntities);
}
