package br.com.devsuperior.dscommerce.adapter.input.controller.order;

import br.com.devsuperior.dscommerce.application.domain.Order;
import br.com.devsuperior.dscommerce.application.port.input.order.CreateOrderUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping(path = "/order")
public class OrderController implements SwaggerOrder{

    private final CreateOrderUseCase createOrderUseCase;

    @Transactional
    @PreAuthorize("hasAuthority('SCOPE_AUTHORITY_USER')")
    @PostMapping(path = "/create")
    public ResponseEntity<Order> createOrder(@RequestHeader(value = "Authorization") String authorization,
                                             @Valid @RequestBody Order order) {

        Order orderToCreate = createOrderUseCase.createOrder(order);

        return ResponseEntity.status(HttpStatus.CREATED).body(orderToCreate);
    }

}
