package br.com.devsuperior.dscommerce.adapter.input.controller.order;

import br.com.devsuperior.dscommerce.adapter.input.controller.handler.exception.ServiceUnavailableException;
import br.com.devsuperior.dscommerce.application.domain.exception.OrderNotFoundException;
import br.com.devsuperior.dscommerce.application.domain.Order;
import io.swagger.v3.oas.annotations.Operation;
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
import org.springframework.web.bind.annotation.RequestHeader;

@Tag(name = "Pedidos", description = "Endpoints para gerenciamento e criação de pedidos (Orders)")
@ApiResponses(value = {
        @ApiResponse(responseCode = "400", description = "Erro na validação das informações do pedido",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = MethodArgumentNotValidException.class))}),

        @ApiResponse(responseCode = "401", description = "Sessão expirada ou usuário não autorizado",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = ServiceUnavailableException.class))}),

        @ApiResponse(responseCode = "404", description = "Produto ou recurso vinculado ao pedido não encontrado",
                content = {@Content(mediaType = "application/json",
                        schema = @Schema(implementation = OrderNotFoundException.class))}),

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
public interface SwaggerOrder {

    @Operation(summary = "Criar um novo pedido", description = "Este endpoint registra um novo pedido com seus respectivos itens e calcula o valor total.", method = "POST")
    @ApiResponse(responseCode = "201", description = "Pedido criado e processado com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Order.class),
                    examples = @ExampleObject(
                            name = "Sucesso",
                            summary = "Exemplo de retorno de pedido criado",
                            value = """
                            {
                              "id": 45,
                              "orderItem": [
                                {
                                  "id": 101,
                                  "product": "PlayStation 5",
                                  "quantity": 1,
                                  "price": 4500.00
                                },
                                {
                                  "id": 102,
                                  "product": "Jogo Elden Ring",
                                  "quantity": 2,
                                  "price": 300.00
                                }
                              ],
                              "total": 5100.00
                            }
                            """
                    )))
    ResponseEntity<Order> createOrder(
            @RequestHeader(value = "Authorization") String authorization,
            @RequestBody(description = "Dados de entrada contendo os itens do pedido. O 'id' do pedido e os preços/totais são gerados pelo servidor.") Order order);
}