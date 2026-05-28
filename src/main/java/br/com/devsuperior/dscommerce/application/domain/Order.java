package br.com.devsuperior.dscommerce.application.domain;

import java.util.List;

public class Order {

    private Long id;

    private List<OrderItem> orderItem;

    private Double total = 0.0;



    public Order(Long id, List<OrderItem> orderItem) {
        this.id = id;
        this.orderItem = orderItem;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<OrderItem> getOrderItem() {
        return orderItem;
    }

    public void setOrderItem(List<OrderItem> orderItem) {
        this.orderItem = orderItem;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
}
