package br.com.devsuperior.dscommerce.adapter.input.dto.errorDto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;


@AllArgsConstructor
@Data
public class ResponseErrorDto{

    private Instant timestamp;
    private Integer status;
    private String error;
    private String path;
}
