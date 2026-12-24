package com.irs.productservice.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(

        @NotBlank(message = "Nombre del producto es requerido")
        @Size(max = 150, message = "Nombre del producto no puede exceder de 150 caracteres")
        String name,

        @NotBlank(message = "SKU es requerido")
        @Size(max = 50,message = "SKU no puede exceder de 50 caracteres")
        String sku,

        @NotBlank(message = "Descripción es requerida")
        @Size(max = 1000,message = "Descripción no puede exceder de 1000 caracteres")
        String description,

        @NotNull(message = "Precio es requerido")
        @DecimalMin(value="0.01", message = "Precio debe ser mayor que cero")
        @Digits(integer = 10, fraction = 2, message = "Precio debe tener hasta 10 dígitos enteros y 2 decimales")
        BigDecimal price,

        @NotNull(message = "Stock es requerido")
        @PositiveOrZero(message = "Stock no puede ser negativo")
        Integer stockQuantity
) {
}
