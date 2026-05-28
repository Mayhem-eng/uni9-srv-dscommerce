package br.com.devsuperior.dscommerce.adapter.input.controller.user;

import br.com.devsuperior.dscommerce.adapter.input.controller.handler.exception.ServiceUnavailableException;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundUserException;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.UserDto.UserUpdateRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.beans.factory.BeanInitializationException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@Tag(name = "Usuários", description = "Endpoints para registro, atualização e gerenciamento de usuários")
@ApiResponses(value = {
        @ApiResponse(responseCode = "400", description = "Erro na validação das informações do usuário",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = MethodArgumentNotValidException.class))}),

        @ApiResponse(responseCode = "401", description = "Sessão expirada ou não autorizado",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = ServiceUnavailableException.class))}),

        @ApiResponse(responseCode = "404", description = "Usuário não encontrado.",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = NotFoundUserException.class))}),

        @ApiResponse(responseCode = "429", description = "Too Many Requests",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = ServiceUnavailableException.class))}),

        @ApiResponse(responseCode = "500", description = "Erro interno no servidor da aplicação.",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = BeanInitializationException.class))}),

        @ApiResponse(responseCode = "503", description = "Transação com Banco de Dados indisponível ou com erro",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(oneOf = {DataAccessException.class}))})
})
public interface SwaggerUser {

    @Operation(summary = "Registrar um novo usuário", description = "Permite o auto-cadastro de novos clientes no sistema. As permissões (roles) são atribuídas internamente por padrão.", method = "POST")
    @ApiResponse(responseCode = "201", description = "Usuário registrado com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno após o cadastro",
                            value = """
                            {
                              "id": 12,
                              "name": "Alex Green",
                              "email": "alex@gmail.com",
                              "phone": "999999999",
                              "birthDate": "25/08/1995"
                            }
                            """
                    )))
    ResponseEntity<UserResponseDto> createUser(UserRequestDto userRequestDto);

    @Operation(summary = "Atualizar dados do usuário", description = "Modifica informações cadastrais de um usuário específico baseado em seu ID.", method = "PUT")
    @ApiResponse(responseCode = "200", description = "Dados do usuário atualizados com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno pós-atualização",
                            value = """
                            {
                              "id": 12,
                              "name": "Alex Green Alterado",
                              "email": "alex.new@gmail.com",
                              "phone": "988888888",
                              "birthDate": "25/08/1995"
                            }
                            """
                    )))
    ResponseEntity<UserResponseDto> updateUser(
            @RequestHeader(value = "Authorization") String authorization,
            @Parameter(description = "ID do usuário a ser atualizado", example = "12") Long id,
            UserUpdateRequestDto userRequestDto
    );

    @Operation(summary = "Listar todos os usuários registrados", description = "Retorna uma lista abrangente de todos os usuários do sistema. Requer privilégios administrativos.", method = "GET")
    @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de listagem administrativa",
                            value = """
                            [
                              {
                                "id": 12,
                                "name": "Alex Green",
                                "email": "alex@gmail.com",
                                "phone": "999999999",
                                "birthDate": "25/08/1995"
                              },
                              {
                                "id": 13,
                                "name": "Maria Brown",
                                "email": "maria@gmail.com",
                                "phone": "977777777",
                                "birthDate": "10/05/1990"
                              }
                            ]
                            """
                    )))
    ResponseEntity<List<UserResponseDto>> findAllUser(
            @RequestHeader(value = "Authorization") String authorization
    );
}