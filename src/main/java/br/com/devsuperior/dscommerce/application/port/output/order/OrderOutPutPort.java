package br.com.devsuperior.dscommerce.application.port.output.order;

import br.com.devsuperior.dscommerce.application.domain.Order;

public interface OrderOutPutPort {

    Order criarPedido(Order order);
}
