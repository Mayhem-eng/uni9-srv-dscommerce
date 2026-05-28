package br.com.devsuperior.dscommerce.adapter.input.controller.auth;

import br.com.devsuperior.dscommerce.adapter.input.controller.handler.exception.ServiceUnavailableException;
import br.com.devsuperior.dscommerce.adapter.input.dto.authDto.LoginRequest;
import br.com.devsuperior.dscommerce.adapter.input.dto.authDto.LoginResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.BeanInitializationException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;

@Tag(name = "Autenticação", description = "Endpoints para gerenciamento de sessões, login e geração de tokens JWT")
@ApiResponses(value = {
        @ApiResponse(responseCode = "400", description = "Requisição inválida ou dados malformatados",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = MethodArgumentNotValidException.class))}),

        @ApiResponse(responseCode = "401", description = "Credenciais inválidas (E-mail ou senha incorretos)",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = ServiceUnavailableException.class))}),

        @ApiResponse(responseCode = "429", description = "Too Many Requests",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = ServiceUnavailableException.class))}),

        @ApiResponse(responseCode = "500", description = "Erro interno no servidor da aplicação.",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = BeanInitializationException.class))}),

        @ApiResponse(responseCode = "503", description = "Serviço de autenticação ou banco de dados indisponível",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(oneOf = {DataAccessException.class}))})
})
public interface SwaggerAuth {

    @Operation(summary = "Realizar login de usuário", description = "Autentica as credenciais do usuário (e-mail e senha) e retorna um Token JWT válido por 3 horas para acesso aos endpoints protegidos.", method = "POST")
    @ApiResponse(responseCode = "200", description = "Autenticação realizada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = LoginResponse.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno com Token JWT",
                            value = """
                            {
                              "accessToken": "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3N1ZXIiOiJkc2NvbW1lcmNlLWJhY2tlbmQiLCJzdWJqZWN0IjoiYWxleEBnbWFpbC5jb20iLCJzY29wZSI6WyJTQ09QRV9BVVRIT1JJVFlfVVNFUiJdLCJpYXQiOjE3MTU2OTEyMDAsImV4cCI6MTcxNTcwMjAwMH0...",
                              "expiresIn": "2026-05-20T22:30:00Z"
                            }
                            """
                    )))
    ResponseEntity<LoginResponse> login(LoginRequest loginRequest) throws BadRequestException;
}