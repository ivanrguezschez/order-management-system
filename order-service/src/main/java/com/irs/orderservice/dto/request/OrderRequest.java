package com.irs.orderservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record OrderRequest(

        @NotNull(message = "Id del usuario es requerido")
        @Positive(message = "Id del usuario debe ser positivo")
        Long userId,

        @NotEmpty(message = "La orden debe contener al menos un elemento")
        List<@Valid OrderItemRequest> items
) {
}
