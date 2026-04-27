package com.fiabilidev.repository.notifications;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fiabilidev.domain.notifications.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    List<Notification> findByUserId(Long userId);
}
