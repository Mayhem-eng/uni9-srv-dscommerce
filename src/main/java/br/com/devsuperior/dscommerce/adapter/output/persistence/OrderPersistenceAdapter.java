package br.com.devsuperior.dscommerce.adapter.output.persistence;

import br.com.devsuperior.dscommerce.adapter.input.mapper.order.OrderMapper;
import br.com.devsuperior.dscommerce.adapter.input.mapper.orderItem.OrderItemMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.OrderEntity;
import br.com.devsuperior.dscommerce.adapter.output.repository.OrderItemJpaRepository;
import br.com.devsuperior.dscommerce.adapter.output.repository.OrderJpaRepository;
import br.com.devsuperior.dscommerce.application.domain.Order;
import br.com.devsuperior.dscommerce.application.port.output.order.OrderOutPutPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Component
public class OrderPersistenceAdapter implements OrderOutPutPort {

    private final OrderItemJpaRepository orderItemJpaRepository;

    private final OrderJpaRepository orderJpaRepository;

    private final OrderMapper orderMapper;

    private final OrderItemMapper orderItemMapper;

    @Transactional
    @Override
    public Order criarPedido(Order order) {

        OrderEntity orderEntity = orderMapper.toEntityFromDomain(order);

        if(orderEntity.getOrderItem() != null){

            orderEntity.getOrderItem().forEach(orderItemEntity ->
                    orderItemEntity.setOrderEntity(orderEntity));

        }

        OrderEntity savedOrder = orderJpaRepository.save(orderEntity);

        return orderMapper.toDomainFromEntity(savedOrder);

    }
}
