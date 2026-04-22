package br.com.devsuperior.dscommerce.application.port.output.product;

import br.com.devsuperior.dscommerce.application.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductOutputPort {

    Product salvarProduto(Product product);
    Boolean deletarProduto(String name);
    Product atualizarProduto(Product product);
    Optional<Product> buscarProdutoPorId(Long id);
//    Boolean existeProdutoComId(Long id);
    List<Product> buscarTodosOsProdutos();
//    Optional<Product> buscarPorCategoriaId(Long categoryId);
//    Optional<Product> buscarPorNome(String name);
    Boolean existeProduto(String name);

}
