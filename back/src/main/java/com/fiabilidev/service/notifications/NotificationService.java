package com.fiabilidev.service.notifications;

import java.util.List;

import com.fiabilidev.dto.notifications.NotificationDTO;

public interface NotificationService {

    List<NotificationDTO> getNotificationsByUserId(Long userId);

    NotificationDTO createNotification(NotificationDTO notificationDTO);

    void notifyAllAdvisors(String message);

    void notifyAppUser(Long appClient, String message);

    void markNotificationsAsRead(Long userId);
}
