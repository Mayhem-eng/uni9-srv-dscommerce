package br.com.devsuperior.dscommerce.adapter.input.controller.product;

import br.com.devsuperior.dscommerce.adapter.input.controller.handler.exception.ServiceUnavailableException;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductRequestDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductResponseDto;
import br.com.devsuperior.dscommerce.adapter.input.dto.productDto.ProductUpdateRequestDto;
import br.com.devsuperior.dscommerce.application.domain.exception.NotFoundProductException;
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

import java.rmi.UnexpectedException;
import java.util.List;

@Tag(name = "Produtos", description = "Endpoints para gerenciamento do catálogo de produtos")
@ApiResponses(value = {
        @ApiResponse(responseCode = "400", description = "Erro na validação de informações do produto",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = MethodArgumentNotValidException.class))}),

        @ApiResponse(responseCode = "401", description = "Sessão expirada ou não autorizado",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = ServiceUnavailableException.class))}),

        @ApiResponse(responseCode = "404", description = "Produto ou Categoria não encontrado.",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = NotFoundProductException.class))}),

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
public interface SwaggerProduct {

    @Operation(summary = "Criar um novo produto", description = "Este endpoint cadastra um novo produto no catálogo.", method = "POST")
    @ApiResponse(responseCode = "201", description = "Produto criado com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ProductResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno de criação",
                            value = """
                            {
                              "id": 1,
                              "name": "Smart TV 55",
                              "description": "Smart TV 4K LED com inteligência artificial",
                              "price": 2899.90,
                              "imgUrl": "https://imagem.com/tv.jpg",
                              "category": "Eletrônicos",
                              "quantity": 15
                            }
                            """
                    )))
    ResponseEntity<ProductResponseDto> createProduct(
            @RequestHeader(value = "Authorization") String authorization,
            ProductRequestDto productRequestDto
    ) throws UnexpectedException;

    @Operation(summary = "Buscar produto por ID", description = "Retorna os detalhes de um produto com base no ID fornecido.", method = "GET")
    @ApiResponse(responseCode = "200", description = "Produto localizado com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ProductResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno por ID",
                            value = """
                            {
                              "id": 1,
                              "name": "Smart TV 55",
                              "description": "Smart TV 4K LED",
                              "price": 2899.90,
                              "imgUrl": "https://imagem.com/tv.jpg",
                              "category": "Eletrônicos",
                              "quantity": 15
                            }
                            """
                    )))
    ResponseEntity<ProductResponseDto> findById(
            @Parameter(description = "ID do produto a ser consultado", example = "1") Long id
    );

    @Operation(summary = "Listar todos os produtos", description = "Retorna o catálogo completo de produtos.", method = "GET")
    @ApiResponse(responseCode = "200", description = "Lista de produtos retornada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ProductResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de listagem",
                            value = """
                            [
                              {
                                "id": 1,
                                "name": "Smart TV 55",
                                "description": "Smart TV 4K LED",
                                "price": 2899.90,
                                "imgUrl": "https://imagem.com/tv.jpg",
                                "category": "Eletrônicos",
                                "quantity": 15
                              }
                            ]
                            """
                    )))
    ResponseEntity<List<ProductResponseDto>> findAll();

    @Operation(summary = "Atualizar um produto existente", description = "Atualiza os dados de um produto existente baseado no ID.", method = "PUT")
    @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ProductResponseDto.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno pós-atualização",
                            value = """
                            {
                              "id": 1,
                              "name": "Smart TV 55 Alterada",
                              "description": "Smart TV 4K LED OLED",
                              "price": 3100.00,
                              "imgUrl": "https://imagem.com/tv.jpg",
                              "category": "Eletrônicos",
                              "quantity": 10
                            }
                            """
                    )))
    ResponseEntity<ProductResponseDto> update(
            @RequestHeader(value = "Authorization") String authorization,
            @Parameter(description = "ID do produto a ser atualizado", example = "1") Long id,
            ProductUpdateRequestDto dto
    );

    @Operation(summary = "Deletar um produto", description = "Remove um produto do catálogo através de seu ID.", method = "DELETE")
    @ApiResponse(responseCode = "204", description = "Produto removido com sucesso")
    ResponseEntity<Void> delete(
            @RequestHeader(value = "Authorization") String authorization,
            @Parameter(description = "ID do produto a ser removido", example = "1") Long id
    );
}