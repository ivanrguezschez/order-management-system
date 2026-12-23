package com.irs.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank(message = "Nombre es requerido")
        @Size(max = 100, message = "Nombre no puede exceder de 100 caracteres")
        String name,

        @NotBlank(message = "Email es requerido")
        @Email(message = "Por favor, proporciona un correo válido")
        @Size(max = 150, message = "Email no puede exceder de 150 caracteres")
        String email,

        @Size(max = 20, message = "Número de teléfono no puede exceder de 20 caracteres")
        String phone
) {
}