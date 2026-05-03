package br.com.devsuperior.dscommerce.application.domain.exception;

public class NotFoundProductException extends RuntimeException {
    public NotFoundProductException(String produtoNaoEncontrado) {
        super(produtoNaoEncontrado);
    }
}
