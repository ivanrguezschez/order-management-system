package com.irs.notificationservice.service;

import com.irs.notificationservice.dto.NotificationRequest;
import com.irs.notificationservice.dto.NotificationResponse;
import com.irs.notificationservice.entity.Notification;
import com.irs.notificationservice.enums.NotificationStatus;
import com.irs.notificationservice.exception.NotificationNotFoundException;
import com.irs.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Transactional
    public NotificationResponse createNotification(NotificationRequest notificationRequest) {
        Notification notification =new Notification();
        notification.setUserId(notificationRequest.userId());
        notification.setTitle(notificationRequest.title());
        notification.setMessage(notificationRequest.message());
        notification.setType(notificationRequest.type());
        notification.setStatus(NotificationStatus.UNREAD);
        Notification notificationSaved = this.notificationRepository.save(notification);

        return mapToResponse(notificationSaved);
    }

    public List<NotificationResponse> getNotificationByUserId(Long userId) {
        return this.notificationRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<NotificationResponse> getUnreadNotifications(Long userId) {
        return this.notificationRepository.findByUserIdAndStatusOrderByCreatedAtDesc(userId,NotificationStatus.UNREAD)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional
    public NotificationResponse markAsRead(Long notificationId) {
        Notification notification = this.notificationRepository.findById(notificationId)
                .orElseThrow(() -> new NotificationNotFoundException("Notificación con id " + notificationId + " no encontrada"));

        if (notification.getStatus() == NotificationStatus.UNREAD) {
            notification.setStatus(NotificationStatus.READ);
            notification.setReadAt(LocalDateTime.now());
        }

        Notification notificationUpdated = this.notificationRepository.save(notification);

        return mapToResponse(notificationUpdated);
    }

    private NotificationResponse mapToResponse(Notification notification) {
        return new NotificationResponse(
                notification.getId(),
                notification.getUserId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getType(),
                notification.getStatus(),
                notification.getCreatedAt(),
                notification.getReadAt()
        );
    }
}
