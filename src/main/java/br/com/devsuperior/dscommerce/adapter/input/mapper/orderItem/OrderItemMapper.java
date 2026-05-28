package br.com.devsuperior.dscommerce.adapter.input.mapper.orderItem;

import br.com.devsuperior.dscommerce.adapter.output.Entity.OrderItemEntity;
import br.com.devsuperior.dscommerce.application.domain.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderItemMapper {

    OrderItemEntity toDomainFromEntity(OrderItem item);
}
