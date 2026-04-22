package br.com.devsuperior.dscommerce.adapter.output.persistence;

import br.com.devsuperior.dscommerce.adapter.input.mapper.product.ProductMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.ProductJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.Product;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundProductException;
import br.com.devsuperior.dscommerce.application.port.output.product.ProductOutputPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductOutputPort {

    private final ProductJpaRepository productJpaRepository;
    private final ProductMapper productMapper;


    @Override
    public Product salvarProduto(Product product) {
        ProductEntity productEntity = productJpaRepository
                .save(productMapper.fromDomainToEntity(product));

        return productMapper.fromEntityToDomain(productEntity);
    }

    @Override
    public Boolean deletarProduto(String name) {
        return productJpaRepository.deleteByName(name);
    }


    @Override
    public Product atualizarProduto(Product product) {
            ProductEntity productUpdate = productJpaRepository.getReferenceById(product.getId());

            if(productUpdate.getName() != null) {
                productUpdate.atualizarProduto(product);

                return productMapper.fromEntityToDomain(productJpaRepository.save(productUpdate));
            }
            else{
                return null;
            }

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
