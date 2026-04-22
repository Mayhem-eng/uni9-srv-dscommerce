package br.com.devsuperior.dscommerce.application.domain.exception;

public class DuplicateProductNameException extends RuntimeException {

    public DuplicateProductNameException(String message) {
        super(message);
    }
}
