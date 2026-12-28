package com.irs.orderservice.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OrderItemRequest(

    @NotNull(message = "Id del producto es requerido")
    @Positive(message = "Id del producto debe ser positivo")
    Long productId,

    @NotNull(message = "Cantidad es requerida")
    @Positive(message = "Cantidad debe ser mayor que cero")
    Integer quantity

    //@NotNull(message = "Precio unitario es requerida")
    //@Positive(message = "Precio unitario debe ser mayor que cero")
    //BigDecimal unitPrice
) {
}
