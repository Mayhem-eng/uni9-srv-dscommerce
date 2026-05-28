package br.com.devsuperior.dscommerce.adapter.input.dto.authDto;

import java.time.Instant;

public record LoginResponse(String accessToken, Instant expiresIn) {
}
