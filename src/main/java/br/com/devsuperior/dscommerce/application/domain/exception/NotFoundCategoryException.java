package br.com.devsuperior.dscommerce.application.domain.exception;

public class NotFoundCategoryException extends RuntimeException {

    public NotFoundCategoryException(String s) {
        super(s);
    }
}
