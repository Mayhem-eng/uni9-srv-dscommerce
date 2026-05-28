package br.com.devsuperior.dscommerce.adapter.input.controller.product;

import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductUpdateRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.mapper.product.ProductMapper;
import br.com.devsuperior.dscommerce.application.domain.Product;
import br.com.devsuperior.dscommerce.application.port.input.product.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.rmi.UnexpectedException;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/product")
public class ProductController implements SwaggerProduct{


    private final ProductMapper productMapper;
    private final CreateProductUseCase createProductUseCase;
    private final FindByIdProductUseCase findByIdProductUseCase;
    private final FindAllProductUseCase findAllProductUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final DeleteProductUseCase deleteProductUseCase;


    @PreAuthorize("hasAuthority('SCOPE_AUTHORITY_ADMIN')")
    @PostMapping(path = "/create")
    public ResponseEntity<ProductResponseDto> createProduct( @RequestHeader(value = "Authorization") String authorization,
                                                             @RequestBody @Valid ProductRequestDto productRequestDto) throws UnexpectedException {

            Product product = productMapper.fromRequesttoDomain(productRequestDto);

            Product productCreate = createProductUseCase.createProduct(product);

            ProductResponseDto responseDto = productMapper.fromDomainToResponseDto(productCreate);

            return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);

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


    @PreAuthorize("hasAuthority('SCOPE_AUTHORITY_ADMIN')")
    @PutMapping(value = "/{id}")
    public ResponseEntity<ProductResponseDto> update( @RequestHeader(value = "Authorization") String authorization,
                                                      @PathVariable Long id, @Valid @RequestBody ProductUpdateRequestDto dto) {

        Product product = new  Product();
        productMapper.updateProductToRequestFromDomain(id, dto, product);

        Product newProduct = updateProductUseCase.updateProduct(id, product);

        return ResponseEntity.ok().body(productMapper.fromDomainToResponseDto(newProduct));

    }

    @PreAuthorize("hasAuthority('SCOPE_AUTHORITY_ADMIN')")
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete( @RequestHeader(value = "Authorization") String authorization,
                                        @PathVariable Long id) {


        Product product = findByIdProductUseCase.findById(id);
        deleteProductUseCase.deleteProduct(product.getId());



        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();


    }

}
