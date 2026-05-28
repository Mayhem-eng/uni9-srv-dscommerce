package br.com.devsuperior.dscommerce.application.port.input.order;

import br.com.devsuperior.dscommerce.application.domain.Order;

public interface CreateOrderUseCase {

    Order createOrder(Order order);
}
