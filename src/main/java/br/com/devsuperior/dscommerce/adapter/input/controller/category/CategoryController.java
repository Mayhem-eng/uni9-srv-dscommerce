package br.com.devsuperior.dscommerce.adapter.input.controller.category;

import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.mapper.category.CategoryMapper;
import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.port.input.category.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/category")
public class CategoryController implements SwaggerCategory{

    private final CreateCategoryUseCase createCategoryUseCase;
    private final FindByIdCategoryUseCase findByIdCategoryUseCase;
    private final FindAllCategoryUseCase findAllCategoryUseCase;
    private final CategoryMapper categoryMapper;
    private final UpdateCategoryUseCase updateCategoryUseCase;
    private final DeleteCategoryUseCase deleteCategoryUseCase;


    @PreAuthorize("hasAuthority('SCOPE_AUTHORITY_ADMIN')")
    @PostMapping(path = "/create")
    public ResponseEntity<CategoryResponseDto> createCategory( @RequestHeader(value = "Authorization") String authorization,
                                                               @RequestBody @Valid CategoryRequestDto categoryRequestDto){

        Category category = createCategoryUseCase.createCategory(
                                categoryMapper.fromRequestToCategory(categoryRequestDto));

        CategoryResponseDto responseDto = categoryMapper.fromCategoryToResponseDto(category);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @PreAuthorize("hasAuthority('SCOPE_AUTHORITY_ADMIN')")
    @GetMapping(value = "/{id}")
    public ResponseEntity<CategoryResponseDto> findById( @RequestHeader(value = "Authorization") String authorization,
                                                         @PathVariable Long id) {

        Category category = findByIdCategoryUseCase.findById(id);

        CategoryResponseDto responseDto = categoryMapper.fromCategoryToResponseDto(category);

        return ResponseEntity.ok().body(responseDto);

    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> findAll(){

        List<Category> categories = findAllCategoryUseCase.findAll();

        List<CategoryResponseDto> response = categoryMapper.fromCategoryToCategoryrResponse(categories);

        return ResponseEntity.ok().body(response);

    }


    @PutMapping(value = "/{id}")
    public ResponseEntity<CategoryResponseDto> update( @RequestHeader(value = "Authorization") String authorization,
                                                       @PathVariable Long id, @Valid @RequestBody CategoryRequestDto dto) {

        Category newCategory = categoryMapper.fromRequestToCategory(dto);

        Category categoryUpdate = updateCategoryUseCase.updateCategory(id, newCategory);

        CategoryResponseDto responseDto = categoryMapper.fromCategoryToResponseDto(categoryUpdate);

        return ResponseEntity.ok().body(responseDto);

    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete( @RequestHeader(value = "Authorization") String authorization,
                                        @PathVariable Long id) {

        if(deleteCategoryUseCase.deleteCategory(id)){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();


    }

}
