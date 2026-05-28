package br.com.devsuperior.dscommerce.adapter.input.controller.handler.exception;

public class ServiceUnavailableException extends RuntimeException {
    public ServiceUnavailableException(String message) {
        super(message);
    }
}
