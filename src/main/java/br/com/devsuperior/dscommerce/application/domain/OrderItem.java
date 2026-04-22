package br.com.devsuperior.dscommerce.application.domain;

public class OrderItem {

    private final Integer quantity;

    private final Double price;

    public OrderItem(Integer quantity, Double price) {
        this.quantity = quantity;
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }
}
