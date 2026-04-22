package br.com.devsuperior.dscommerce.config;

import br.com.devsuperior.dscommerce.adapter.output.persistence.CategoryPersistenceAdapter;
import br.com.devsuperior.dscommerce.adapter.output.persistence.ProductPersistenceAdapter;
import br.com.devsuperior.dscommerce.application.port.input.product.CreateProductUseCase;
import br.com.devsuperior.dscommerce.application.port.output.product.CategoryOutputPort;
import br.com.devsuperior.dscommerce.application.usecase.CategoryService;
import br.com.devsuperior.dscommerce.application.usecase.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfigBeans {

    @Bean
    public ProductService productService(ProductPersistenceAdapter productPersistenceAdapter, CategoryPersistenceAdapter categoryPersistenceAdapter) {
        return new ProductService(productPersistenceAdapter, categoryPersistenceAdapter);
    }

    @Bean
    public CategoryService categoryService(CategoryPersistenceAdapter categoryPersistenceAdapter){
        return new CategoryService(categoryPersistenceAdapter);
    }
}
