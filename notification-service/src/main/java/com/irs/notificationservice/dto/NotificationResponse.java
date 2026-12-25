package com.irs.notificationservice.dto;

import com.irs.notificationservice.enums.NotificationStatus;
import com.irs.notificationservice.enums.NotificationType;

import java.time.LocalDateTime;

public record NotificationResponse(
        Long id,
        Long userId,
        String  title,
        String message,
        NotificationType type,
        NotificationStatus status,
        LocalDateTime createdAt,
        LocalDateTime readAt
) {
}
