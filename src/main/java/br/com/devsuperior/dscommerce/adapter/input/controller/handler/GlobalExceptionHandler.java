package br.com.devsuperior.dscommerce.adapter.input.controller.handler;

import br.com.devsuperior.dscommerce.adapter.input.controller.handler.exception.ServiceUnavailableException;
import br.com.devsuperior.dscommerce.adapter.input.dto.errorDto.ResponseErrorDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.errorDto.ValidationErrorDto;
import br.com.devsuperior.dscommerce.application.domain.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.time.Instant;

import static org.springframework.http.HttpStatus.SERVICE_UNAVAILABLE;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<Object> handleException(ServiceUnavailableException ex,  HttpServletRequest request) {


        HttpStatus status = HttpStatus.SERVICE_UNAVAILABLE;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), "Servico indisponivel", request.getRequestURI());

        responseErrorDto.setError(ex.getMessage());

        return ResponseEntity.status(status).body(responseErrorDto);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseErrorDto> methodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;

        ValidationErrorDto err = new ValidationErrorDto(Instant.now(), status.value(), "Dados invalidos", request.getRequestURI());

        for(FieldError fieldError : ex.getBindingResult().getFieldErrors()){
            err.addError(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return ResponseEntity.status(status).body(err);
    }


    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ResponseErrorDto> domainException(DomainException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.BAD_REQUEST;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getRequestURI());

        return ResponseEntity.status(status).body(responseErrorDto);

    }

    @ExceptionHandler(NotFoundCategoryException.class)
    public ResponseEntity<ResponseErrorDto> notFoundCategoryException(NotFoundCategoryException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.NOT_FOUND;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);

    }

    @ExceptionHandler(NotFoundProductException.class)
    public ResponseEntity<ResponseErrorDto> notFoundProductException(NotFoundProductException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.NOT_FOUND;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);

    }

    @ExceptionHandler(DuplicateProductNameException.class)
    public ResponseEntity<ResponseErrorDto> duplicateProductNameException(DuplicateProductNameException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.CONFLICT;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);
    }

    @ExceptionHandler(DuplicateCategoryNameException.class)
    public ResponseEntity<ResponseErrorDto> duplicateCategoryNameException(DuplicateCategoryNameException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;

        ResponseErrorDto responseErrorDto  = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);
    }

    @ExceptionHandler(DuplicateUserException.class)
    public ResponseEntity<ResponseErrorDto> duplicateUserException(DuplicateUserException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.CONFLICT;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ResponseErrorDto> badCredentialsException(BadCredentialsException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNAUTHORIZED;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);

    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ResponseErrorDto> accessDeniedException(AccessDeniedException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.FORBIDDEN;

        ResponseErrorDto responseErrorDto =  new ResponseErrorDto(Instant.now(), status.value(), "Requisicao requer elevacao, consulte seu administrador", request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);

    }

    @ExceptionHandler(InsufficientQuantityProductException.class)
    public ResponseEntity<ResponseErrorDto>  insufficientQuantityProductException(InsufficientQuantityProductException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ResponseErrorDto responseErrorDto =  new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ResponseErrorDto> orderNotFoundException(OrderNotFoundException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);
    }

    @ExceptionHandler(RedisConnectionFailureException.class)
    public ResponseEntity<ResponseErrorDto> redisConnectionFailureException(RedisConnectionFailureException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.SERVICE_UNAVAILABLE;

        ResponseErrorDto responseErrorDto = new ResponseErrorDto(Instant.now(), status.value(), ex.getMessage(), request.getContextPath());

        return ResponseEntity.status(status).body(responseErrorDto);
    }

}
