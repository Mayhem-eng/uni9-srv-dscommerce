package br.com.devsuperior.dscommerce.application.domain.exception;

public class InsufficientQuantityProductException extends RuntimeException {
    public InsufficientQuantityProductException(String s) {
        super(s);
    }
}
