package com.fiabilidev.impl.notifications;

import java.util.List;

import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.repository.users.AppInternalUserRepository;
import org.springframework.stereotype.Service;

import com.fiabilidev.domain.notifications.Notification;
import com.fiabilidev.dto.notifications.NotificationDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.notifications.NotificationRepository;
import com.fiabilidev.service.notifications.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final DtoMapper dtoMapper;
    private final AppInternalUserRepository appInternalUserRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository, DtoMapper dtoMapper,
                                   AppInternalUserRepository appInternalUserRepository) {
        this.notificationRepository = notificationRepository;
        this.dtoMapper = dtoMapper;
        this.appInternalUserRepository = appInternalUserRepository;
    }

    @Override
    public List<NotificationDTO> getNotificationsByUserId(Long userId) {
        return notificationRepository.findByUserId(userId).stream()
                .map(dtoMapper::toNotificationDTO)
                .toList();
    }

    @Override
    public NotificationDTO createNotification(NotificationDTO notificationDTO) {
        Notification notification = dtoMapper.toNotification(notificationDTO);
        Notification savedNotification = notificationRepository.save(notification);
        return dtoMapper.toNotificationDTO(savedNotification);
    }

    @Override
    public void notifyAllAdvisors(String message) {
        List< AppInternalUser> advisors = appInternalUserRepository.findAll();
        for (AppInternalUser advisor : advisors) {
            Notification notification = new Notification(message, advisor.getId());
            notificationRepository.save(notification);
        }
    }

    @Override
    public void notifyAppUser(Long appUser, String message) {
        Notification notification = new Notification(message, appUser);
        notificationRepository.save(notification);
    }

    @Override
    public void markNotificationsAsRead(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserId(userId);
        for (Notification notification : notifications) {
            notification.setRead(true);
            notificationRepository.save(notification);
        }
    }
}