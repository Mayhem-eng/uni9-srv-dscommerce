package br.com.devsuperior.dscommerce.adapter.input.controller.product;

import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.mapper.product.ProductMapper;
import br.com.devsuperior.dscommerce.application.domain.Product;
import br.com.devsuperior.dscommerce.application.port.input.product.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.rmi.UnexpectedException;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/product")
public class ProductController {


    private final ProductMapper productMapper;
    private final CreateProductUseCase createProductUseCase;
    private final FindByIdProductUseCase findByIdProductUseCase;
    private final FindAllProductUseCase findAllProductUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final DeleteProductUseCase deleteProductUseCase;


    @PostMapping(path = "/create")
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody @Valid ProductRequestDto productRequestDto) throws UnexpectedException {

            Product product = productMapper.fromRequesttoDomain(productRequestDto);

//        try {
            Product productCreate = createProductUseCase.createProduct(product);

            ProductResponseDto responseDto = productMapper.fromDomainToResponseDto(productCreate);

            return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);

//        } catch (RuntimeException e) {
//            throw new UnexpectedException("Excecao ao tentar salvar produto");
//        }

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ProductResponseDto> findById(@PathVariable Long id) {
        Product product = findByIdProductUseCase.findById(id);

        ProductResponseDto responseDto = productMapper.fromDomainToResponseDto(product);

        return ResponseEntity.ok().body(responseDto);

    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> findAll(){

        List<Product> products = findAllProductUseCase.findAll();

        return ResponseEntity.status(HttpStatus.OK).body(productMapper.fromDomainToResponseDto(products));



    }


    @PutMapping(value = "/{id}")
    public ResponseEntity<ProductResponseDto> update(@PathVariable Long id, @Valid @RequestBody ProductRequestDto dto) {
        Product product = productMapper.fromRequesttoDomain(dto);
        product.setId(id);

        Product newProduct = updateProductUseCase.updateProduct(id, product);

        return ResponseEntity.ok().body(productMapper.fromDomainToResponseDto(newProduct));

    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {


        Product product = findByIdProductUseCase.findById(id);
        deleteProductUseCase.deleteProduct(product.getId());



        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();


    }

}
