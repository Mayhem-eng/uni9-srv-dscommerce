package br.com.devsuperior.dscommerce.application.domain.exception;

public class NotFoundUserException extends RuntimeException {
    public NotFoundUserException(String userNaoEncontrado) {
        super(userNaoEncontrado);
    }
}
