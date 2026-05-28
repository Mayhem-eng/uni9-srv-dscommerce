package br.com.devsuperior.dscommerce.adapter.output.repository;

import br.com.devsuperior.dscommerce.adapter.output.Entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {
}
