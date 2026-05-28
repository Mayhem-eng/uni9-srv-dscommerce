package br.com.devsuperior.dscommerce.adapter.input.mapper.product;

import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductUpdateRequestDto;
import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.domain.Product;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    @Mapping(source = "category", target = "category", qualifiedByName = "mapperCategory")
    @Mapping(target = "id", ignore = true)
    Product fromRequesttoDomain(ProductRequestDto request);


    @Mapping(source = "category", target = "category", qualifiedByName = "mapperCategoryResponse")
    ProductResponseDto  fromDomainToResponseDto(Product product);

    Product fromEntityToDomain(ProductEntity entity);

    @Mapping(target = "id", ignore = true)
    ProductEntity fromDomainToEntity(Product product);

    void updateEntityFromDomain(Product request, @MappingTarget ProductEntity product);

    List<ProductEntity> fromDomainToEntities(List<Product> products);


    List<Product> fromEntitiesToDomain(List<ProductEntity> products);

    List<ProductResponseDto> fromDomainToResponseDto(List<Product> products);

    @BeanMapping(nullValuePropertyMappingStrategy =  NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "productUpdateRequestDto.category", target = "category", qualifiedByName = "mapperCategory")
    @Mapping(source = "id", target = "id")
    Product updateProductToRequestFromDomain(Long id, ProductUpdateRequestDto productUpdateRequestDto, @MappingTarget Product product);

    @Named("mapperCategory")
    default Category map(String nome){
        return new Category(null, nome);

    }

    @Named("mapperCategoryResponse")
    default String map2(Category category){

        return category.getName();

    }

}
