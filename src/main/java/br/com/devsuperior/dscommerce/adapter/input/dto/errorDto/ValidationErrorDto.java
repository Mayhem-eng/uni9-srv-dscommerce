package br.com.devsuperior.dscommerce.adapter.input.dto.errorDto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class ValidationErrorDto extends ResponseErrorDto {

    private List<FieldMessageDto> errors = new ArrayList<>();

    public ValidationErrorDto(Instant timestamp, Integer status, String error, String path) {

        super(timestamp, status, error, path);

    }

    public void addError(String fieldName, String message) {
        errors.removeIf(error -> error.getFieldName().equals(fieldName));
        errors.add(new FieldMessageDto(fieldName, message));
    }

    public List<FieldMessageDto> getErrors() {
        return errors;
    }
}
