package br.com.devsuperior.dscommerce.adapter.output.repository;

import br.com.devsuperior.dscommerce.adapter.output.Entity.OrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemJpaRepository extends JpaRepository<OrderItemEntity, Long> {
}
