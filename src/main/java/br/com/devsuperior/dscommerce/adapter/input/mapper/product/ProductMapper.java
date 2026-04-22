package br.com.devsuperior.dscommerce.adapter.input.mapper.product;

import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductResponseDto;
import br.com.devsuperior.dscommerce.adapter.output.Entity.CategoryEntity;
import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.domain.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categories", source = "categories", qualifiedByName = "map")
    Product fromRequesttoDomain(ProductRequestDto request);


    ProductResponseDto  fromDomainToResponseDto(Product product);

    Product fromEntityToDomain(ProductEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categories", source = "categories", qualifiedByName = "map2")
    ProductEntity fromDomainToEntity(Product product);

    List<ProductEntity> fromDomainToEntities(List<Product> products);


    List<Product> fromEntitiesToDomain(List<ProductEntity> products);

    @Named("map")
    default List<Category> map(List<String> categories){

        return categories.stream().map(cat -> new Category(null, cat)).collect(Collectors.toList());

    }

    @Named("map2")
    default List<CategoryEntity> map2(List<Category>  categories){

        return categories.stream().map(cat -> new CategoryEntity(cat.getId(), cat.getName())).collect(Collectors.toList());

    }

}
