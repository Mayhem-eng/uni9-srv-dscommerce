package br.com.devsuperior.dscommerce.adapter.input.mapper.order;

import br.com.devsuperior.dscommerce.adapter.input.mapper.orderItem.OrderItemMapper;
import br.com.devsuperior.dscommerce.adapter.output.Entity.OrderEntity;
import br.com.devsuperior.dscommerce.application.domain.Order;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
uses = OrderItemMapper.class)
public interface OrderMapper {

    OrderEntity toEntityFromDomain(Order order);

    Order toDomainFromEntity(OrderEntity orderEntity);
}
