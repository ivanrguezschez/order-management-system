package com.irs.notificationservice.service;

import com.irs.notificationservice.dto.NotificationRequest;
import com.irs.notificationservice.dto.NotificationResponse;

import java.util.List;

public interface NotificationService {

    NotificationResponse createNotification(NotificationRequest notificationRequest);

    List<NotificationResponse> getNotificationByUserId(Long userId);

    List<NotificationResponse> getUnreadNotifications(Long userId);

    NotificationResponse markAsRead(Long notificationId);
}
