package br.com.devsuperior.dscommerce.application.domain;

import br.com.devsuperior.dscommerce.application.domain.enums.OrderStatus;

import java.time.Instant;

public class Order {

    private final Long id;

    private final Instant instant;

    private final OrderStatus status;

    public Order(Long id, Instant instant, OrderStatus status) {
        this.id = id;
        this.instant = instant;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Instant getInstant() {
        return instant;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
