package br.com.devsuperior.dscommerce.application.domain.enums;

public enum OrderStatus {

    WAITING_PAYMENT("WAITING_PAYMENT"),
    PAID("PAID"),
    SHIPPED("SHIPPED"),
    DELIVERED("DELIVERED"),
    CANCELED("CANCELED");

    private final String order;

    OrderStatus(String order) {
        this.order = order;
    }
}
