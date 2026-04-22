package br.com.devsuperior.dscommerce.adapter.input.controller.product;

import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.mapper.category.CategoryMapper;
import br.com.devsuperior.dscommerce.adapter.input.mapper.product.ProductMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.CategoryEntity;
import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.domain.Product;
import br.com.devsuperior.dscommerce.application.port.input.product.CreateProductUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.rmi.UnexpectedException;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/product")
public class ProductController {


    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;
    private final CreateProductUseCase createProductUseCase;


    @PostMapping(path = "/create")
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody @Valid ProductRequestDto productRequestDto) throws UnexpectedException {

            Product product = productMapper.fromRequesttoDomain(productRequestDto);

//        try {
            Product productCreate = createProductUseCase.createProduct(product, product.getCategories());

            ProductResponseDto responseDto = productMapper.fromDomainToResponseDto(productCreate);

            return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);

//        } catch (RuntimeException e) {
//            throw new UnexpectedException("Excecao ao tentar salvar produto");
//        }




    }

}
