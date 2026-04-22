package br.com.devsuperior.dscommerce.adapter.input.controller.category;

import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.mapper.category.CategoryMapper;
import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.port.input.category.CreateCategoryUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/category")
public class CategoryController {

    private final CreateCategoryUseCase createCategoryUseCase;
    private final CategoryMapper categoryMapper;

    @PostMapping(path = "/create")
    public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody @Valid CategoryRequestDto categoryRequestDto){

        Category category = createCategoryUseCase.createCategory(
                                categoryMapper.fromRequestToCategory(categoryRequestDto));

        CategoryResponseDto responseDto = categoryMapper.fromCategoryToResponseDto(category);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }
}
