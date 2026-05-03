package br.com.devsuperior.dscommerce.adapter.output.persistence;

import br.com.devsuperior.dscommerce.adapter.input.mapper.product.ProductMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.ProductJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.Product;
import br.com.devsuperior.dscommerce.application.port.output.product.ProductOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductOutputPort {

    private final ProductJpaRepository productJpaRepository;
    private final ProductMapper productMapper;


    @Transactional
    @Override
    public Product salvarProduto(Product product) {

        ProductEntity productEntity = productJpaRepository
                .save(productMapper.fromDomainToEntity(product));

        return productMapper.fromEntityToDomain(productEntity);
    }

    @Override
    public void deletarProduto(Long id) {
        productJpaRepository.deleteById(id);
    }


    @Override
    public Product atualizarProduto(Product product) {

        ProductEntity productEntity = new ProductEntity();
        productMapper.updateEntityFromDomain(product, productEntity);

        return productMapper.fromEntityToDomain(productJpaRepository.save(productEntity));


    }

    @Override
    public Optional<Product> buscarProdutoPorId(Long id) {

            return productJpaRepository
                    .findById(id)
                    .map(productMapper::fromEntityToDomain);

    }


    @Override
    public List<Product> buscarTodosOsProdutos() {

        List<ProductEntity> listaProdutoEntity = productJpaRepository.findAll();

        return productMapper.fromEntitiesToDomain(listaProdutoEntity);

    }

    @Override
    public Boolean existeProduto(String name) {

        return productJpaRepository.existsByName(name);

    }
}
