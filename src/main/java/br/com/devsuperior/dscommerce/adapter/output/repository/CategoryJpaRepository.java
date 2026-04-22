package br.com.devsuperior.dscommerce.adapter.output.repository;

import br.com.devsuperior.dscommerce.adapter.output.Entity.CategoryEntity;
import br.com.devsuperior.dscommerce.adapter.output.Entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CategoryJpaRepository extends JpaRepository<CategoryEntity, Long> {


    Optional<CategoryEntity> findByName(String name);

    @Query("SELECT p FROM CategoryEntity p WHERE p.name IN :names")
    List<CategoryEntity> buscarCategoriasPorNomes(@Param("names") Set<String> names);
}
