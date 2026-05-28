package br.com.devsuperior.dscommerce.adapter.input.dto.errorDto;

public class FieldMessageDto {
    private String fieldName;
    private String message;

    public FieldMessageDto(String fieldName, String message) {
        this.fieldName = fieldName;
        this.message = message;
    }

    public String getFieldName() {
        return fieldName;
    }

    public String getMessage() {
        return message;
    }
}
