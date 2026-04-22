package br.com.devsuperior.dscommerce.adapter.output.repository;

import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

    @Query("SELECT p FROM ProductEntity p JOIN FETCH p.categories")
    List<ProductEntity> buscarTodosOsProdutos();

    @Query("DELETE FROM ProductEntity p WHERE p.name = :name")
    Boolean deleteByName(@Param("name") String name);

    Boolean existsByName(String name);

}