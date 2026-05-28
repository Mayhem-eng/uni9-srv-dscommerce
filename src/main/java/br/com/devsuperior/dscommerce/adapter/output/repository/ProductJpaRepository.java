package br.com.devsuperior.dscommerce.adapter.output.repository;

import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

//    @Query("SELECT p FROM ProductEntity p JOIN FETCH p.categories")
//    List<ProductEntity> buscarTodosOsProdutos();

    @Transactional
    @Modifying
    @Query("DELETE FROM ProductEntity p WHERE p.name = :name")
    Void deleteByName(@Param("name") String name);

    Boolean existsByNameIgnoreCase(String name);

    Optional<ProductEntity> findByNameIgnoreCase(String name);
}