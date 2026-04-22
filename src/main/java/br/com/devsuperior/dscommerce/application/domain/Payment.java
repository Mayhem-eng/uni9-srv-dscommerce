package br.com.devsuperior.dscommerce.application.domain;

import java.time.Instant;

public class Payment {

    private final Long id;

    private final Instant instant;

    public Payment(Long id, Instant instant) {
        this.id = id;
        this.instant = instant;
    }

    public Long getId() {
        return id;
    }

    public Instant getInstant() {
        return instant;
    }
}
