package br.com.devsuperior.dscommerce.config;

import br.com.devsuperior.dscommerce.adapter.output.persistence.CategoryPersistenceAdapter;
import br.com.devsuperior.dscommerce.adapter.output.persistence.OrderPersistenceAdapter;
import br.com.devsuperior.dscommerce.adapter.output.persistence.ProductPersistenceAdapter;
import br.com.devsuperior.dscommerce.adapter.output.persistence.UserPersistenceAdapter;
import br.com.devsuperior.dscommerce.application.usecase.CategoryService;
import br.com.devsuperior.dscommerce.application.usecase.OrderService;
import br.com.devsuperior.dscommerce.application.usecase.ProductService;
import br.com.devsuperior.dscommerce.application.usecase.UserService;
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

    @Bean
    public UserService  userService(UserPersistenceAdapter userPersistenceAdapter){
        return new UserService(userPersistenceAdapter);
    }

    @Bean
    public OrderService orderService(OrderPersistenceAdapter orderPersistenceAdapter, ProductPersistenceAdapter productPersistenceAdapter) {
        return new OrderService(orderPersistenceAdapter,  productPersistenceAdapter);
    }
}
