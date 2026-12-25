package com.irs.notificationservice.dto;

import com.irs.notificationservice.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NotificationRequest(
        @NotNull(message = "Id de usuario es requerido")
        Long userId,

        @NotBlank(message = "Título es requerido")
        @Size(max = 150)
        String title,

        @NotBlank(message = "Mensaje es requerido")
        @Size(max = 1000)
        String message,

        @NotNull(message = "Tipo de notificacion es requerido")
        NotificationType type
) {
}
