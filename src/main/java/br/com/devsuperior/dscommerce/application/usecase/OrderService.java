package br.com.devsuperior.dscommerce.application.usecase;

import br.com.devsuperior.dscommerce.application.domain.Order;
import br.com.devsuperior.dscommerce.application.domain.Product;
import br.com.devsuperior.dscommerce.application.domain.exception.InsufficientQuantityProductException;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundProductException;
import br.com.devsuperior.dscommerce.application.domain.exception.OrderNotFoundException;
import br.com.devsuperior.dscommerce.application.port.input.order.CreateOrderUseCase;
import br.com.devsuperior.dscommerce.application.port.output.order.OrderOutPutPort;
import br.com.devsuperior.dscommerce.application.port.output.product.ProductOutputPort;

import java.util.HashMap;
import java.util.Map;

public class OrderService implements CreateOrderUseCase {


    private final OrderOutPutPort orderOutPutPort;

    private final ProductOutputPort productOutputPort;

    public OrderService(OrderOutPutPort orderOutPutPort,  ProductOutputPort productOutputPort) {
        this.orderOutPutPort = orderOutPutPort;
        this.productOutputPort = productOutputPort;
    }

    @Override
    public Order createOrder(Order order) {

        Double total = 0.0;
        Map<String, Product> productsToUpdate = new HashMap<>();

        if(order.getOrderItem() == null ||  order.getOrderItem().isEmpty()) {
            throw new OrderNotFoundException("Nenhum pedido foi selecionado");
        }

        order.getOrderItem().forEach(item -> {

            Product product = productOutputPort.buscarPorNome(item.getProduct()).orElseThrow(
                    () -> new NotFoundProductException("O produto " + item.getProduct() + " nao foi encontrado")
            );

            if(product.getQuantity() - item.getQuantity() < 0) {
                throw new InsufficientQuantityProductException("O item " + item.getProduct() + " nao tem estoque o suficientes para a reserva");
            }
            item.setPrice(product.getPrice());

            productsToUpdate.put(item.getProduct(), product);

        });

        order.getOrderItem().forEach(item -> {

            Product product = productsToUpdate.get(item.getProduct());
            order.setTotal(order.getTotal() + product.getPrice() * item.getQuantity());
            product.setQuantity(product.getQuantity() - item.getQuantity());
            productOutputPort.atualizarProduto(product);

            });

        return orderOutPutPort.criarPedido(order);
    }

}
