package br.com.devsuperior.dscommerce.adapter.input.controller.category;

import br.com.devsuperior.dscommerce.adapter.input.controller.handler.exception.ServiceUnavailableException;
import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.categoryDto.CategoryResponseDto;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundCategoryException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

import org.springframework.beans.factory.BeanInitializationException;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@Tag(name = "Categorias", description = "Endpoints para gerenciamento de categorias de produtos")
@ApiResponses(value = {
        @ApiResponse(responseCode = "400", description = "Erro na validação de informações",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = MethodArgumentNotValidException.class))}),

        @ApiResponse(responseCode = "401", description = "Sessão expirada ou não autorizado",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = ServiceUnavailableException.class))}),

        @ApiResponse(responseCode = "404", description = "Recurso não Encontrado.",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = NotFoundCategoryException.class))}),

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
public interface SwaggerCategory {

    @Operation(summary = "Criar uma nova categoria", description = "Este endpoint tem como objetivo cadastrar uma nova categoria no sistema.", method = "POST")
    @ApiResponse(responseCode = "201", description = "Categoria criada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = CategoryResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno de criação",
                            value = """
                            {
                              "id": 1,
                              "name": "Eletrônicos"
                            }
                            """
                    )))
    ResponseEntity<CategoryResponseDto> createCategory(
            @RequestHeader(value = "Authorization") String authorization,
            @RequestBody(description = "Dados para criação da categoria") CategoryRequestDto categoryRequestDto
    );

    @Operation(summary = "Buscar categoria por ID", description = "Este endpoint tem como objetivo consultar uma categoria específica através do seu identificador único.", method = "GET")
    @ApiResponse(responseCode = "200", description = "Consulta efetuada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = CategoryResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno por ID",
                            value = """
                            {
                              "id": 1,
                              "name": "Eletrônicos"
                            }
                            """
                    )))
    ResponseEntity<CategoryResponseDto> findById(
            @RequestHeader(value = "Authorization") String authorization,
            @Parameter(description = "ID da categoria", example = "1") Long id
    );

    @Operation(summary = "Listar todas as categorias", description = "Este endpoint retorna uma lista contendo todas as categorias cadastradas.", method = "GET")
    @ApiResponse(responseCode = "200", description = "Lista de categorias retornada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = CategoryResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno da listagem",
                            value = """
                            [
                              {
                                "id": 1,
                                "name": "Eletrônicos"
                              },
                              {
                                "id": 2,
                                "name": "Livros"
                              }
                            ]
                            """
                    )))
    ResponseEntity<List<CategoryResponseDto>> findAll();

    @Operation(summary = "Atualizar uma categoria existente", description = "Este endpoint atualiza os dados de uma categoria baseada no ID informado.", method = "PUT")
    @ApiResponse(responseCode = "200", description = "Categoria atualizada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = CategoryResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno pós-atualização",
                            value = """
                            {
                              "id": 1,
                              "name": "Eletrônicos Geek"
                            }
                            """
                    )))
    ResponseEntity<CategoryResponseDto> update(
            @RequestHeader(value = "Authorization") String authorization,
            @Parameter(description = "ID da categoria a ser atualizada", example = "1") Long id,
            @RequestBody(description = "Novos dados da categoria") CategoryRequestDto dto
    );

    @Operation(summary = "Excluir uma categoria", description = "Este endpoint remove uma categoria do sistema através do ID.", method = "DELETE")
    @ApiResponse(responseCode = "204", description = "Categoria excluída com sucesso (Sem conteúdo de retorno)")
    ResponseEntity<Void> delete(
            @RequestHeader(value = "Authorization") String authorization,
            @Parameter(description = "ID da categoria a ser excluída", example = "1") Long id
    );
}