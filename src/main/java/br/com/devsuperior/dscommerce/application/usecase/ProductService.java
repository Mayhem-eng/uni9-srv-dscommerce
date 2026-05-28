package br.com.devsuperior.dscommerce.application.usecase;

import br.com.devsuperior.dscommerce.application.domain.Category;
import br.com.devsuperior.dscommerce.application.domain.Product;
import br.com.devsuperior.dscommerce.application.domain.exception.DomainException;
import br.com.devsuperior.dscommerce.application.domain.exception.DuplicateProductNameException;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundCategoryException;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundProductException;
import br.com.devsuperior.dscommerce.application.port.input.product.*;
import br.com.devsuperior.dscommerce.application.port.output.category.CategoryOutputPort;
import br.com.devsuperior.dscommerce.application.port.output.product.ProductOutputPort;

import java.util.List;

public class ProductService implements CreateProductUseCase, UpdateProductUseCase, DeleteProductUseCase, FindAllProductUseCase, FindByIdProductUseCase {

//    Na Arquitetura Hexagonal purista, o seu Domínio (Service)é isolado e não possui
//    anotações do Spring (@Service). Para que o sistema funcione, a camada de Infraestrutura
//    atua como a "cola" que liga todas as peças.
//
//    1. O Papel da Classe de Configuration (A "Montagem")
//
//        Como o Spring não "enxerga" sua Service automaticamente, você cria uma classe @Configuration
//        na Infra. Ela é o manual de instruções do Spring:
//
//        O Pedido: A Controller pede um CreateProductUseCase (a interface).
//
//        A Resolução: O Spring olha na Configuration e vê um método @Bean que retorna essa interface,
//        mas instancia a ProductService real.
//
//        A Injeção: Para criar a ProductService, o Spring vê que ela precisa de dois "ajudantes" no
//        construtor: ProductOutputPort e CategoryOutputPort. Como seu ProductPersistenceAdapters na Infra
//        têm @Component, o Spring os localiza e os "encaixa" dentro da Service.
//
//    2. O Salto entre Camadas (A Execução)
//
//        Quando o método de criar produto é disparado, o dado viaja assim:
//
//        Da Controller para a Service: A Controller chama a interface, mas quem responde
//        é a sua ProductService (que o Spring injetou).
//
//        Da Service para o Adapter: Quando a Service executa productOutputPort.salvarProduto(),
//        ela está chamando uma interface. Mas, como o objeto real ali dentro é o ProductPersistenceAdapter,
//        o código "pula" da camada de aplicação para a camada de infraestrutura, e chama o salvarProducto()
//        la na ProductPersistenceAdapter.
//
//        A Persistência Real: Dentro do Adapter, o objeto de Domínio (puro) é transformado pelo Mapper
//        em uma Entity (JPA). O JpaRepository salva no banco de dados e o processo se inverte: a Entity
//        vira Domínio novamente para retornar à Service.

    private final ProductOutputPort productOutputPort;
    private final CategoryOutputPort categoryOutputPort;

    public ProductService(ProductOutputPort productOutputPort, CategoryOutputPort categoryOutputPort) {
        this.productOutputPort = productOutputPort;
        this.categoryOutputPort = categoryOutputPort;
    }

    @Override
    public Product createProduct(Product product) {

        if(productOutputPort.existeProduto(product.getName())){
            throw new DuplicateProductNameException("O produto " + product.getName() + " ja esta cadastrado");
        };

        Category category = categoryOutputPort.buscarPorNome(product.getCategory().getName()).orElseThrow(
                () -> new NotFoundCategoryException("A categoria " + product.getCategory().getName() + " náo existe")
        );


        Product productSaved = new Product(product.getId(), product.getName(), product.getDescription(), product.getPrice(), product.getImgUrl(), category, product.getQuantity());


        return productOutputPort.salvarProduto(productSaved);
    }

    @Override
    public Product updateProduct(Long id, Product product) {

        Product newProduct = productOutputPort.buscarProdutoPorId(id).orElseThrow(() ->
                new NotFoundProductException("Produto nao encontrado"));

        if(product.getName() != null && productOutputPort.existeProduto(product.getName())){
            throw new DuplicateProductNameException("O produto " + product.getName() + " ja esta cadastrado");
        }


        newProduct.updateProduct(product);

        return productOutputPort.atualizarProduto(newProduct);

    }

    @Override
    public Boolean deleteProduct(Long id) {

        if(productOutputPort.buscarProdutoPorId(id).isPresent()){
            productOutputPort.deletarProduto(id);
            return true;
        }
        throw new NotFoundProductException("Produto nao encontrado");

    }

    @Override
    public List<Product> findAll() {

        List<Product> products = productOutputPort.buscarTodosOsProdutos();

        if(products.isEmpty()){
            throw new DomainException("Nenhum produto cadastrado");
        }

        return products;

    }

    @Override
    public Product findById(Long id) {

        if(id == null) {
            throw new IllegalArgumentException("O id nao pode ser nulo ");
        }

        Product product = productOutputPort.buscarProdutoPorId(id).orElseThrow(
                () -> new NotFoundProductException("Produto nao encontrado")
        );

        return product;


    }
}
