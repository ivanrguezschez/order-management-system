package com.irs.notificationservice.controller;

import com.irs.notificationservice.dto.NotificationRequest;
import com.irs.notificationservice.dto.NotificationResponse;
import com.irs.notificationservice.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public NotificationResponse createNotificationRequest(@Valid @RequestBody NotificationRequest notificationRequest) {
        return this.notificationService.createNotification(notificationRequest);
    }

    @GetMapping("/user/{userId}")
    public List<NotificationResponse> getNotificationByUserId(@PathVariable Long userId) {
        return this.notificationService.getNotificationByUserId(userId);
    }

    @GetMapping("/user/{userId}/unread")
    public List<NotificationResponse> getUnreadNotifications(@PathVariable Long userId) {
        return this.notificationService.getUnreadNotifications(userId);
    }

    @PatchMapping("/{id}/read")
    public NotificationResponse markAsRead(@PathVariable Long id) {
        return this.notificationService.markAsRead(id);
    }
}
