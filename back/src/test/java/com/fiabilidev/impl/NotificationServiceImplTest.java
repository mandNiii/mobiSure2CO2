package com.fiabilidev.impl;

import com.fiabilidev.domain.notifications.Notification;
import com.fiabilidev.dto.notifications.NotificationDTO;
import com.fiabilidev.impl.notifications.NotificationServiceImpl;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.notifications.NotificationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;

class NotificationServiceImplTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private NotificationServiceImpl notificationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getNotificationsByUserId_shouldReturnListOfNotificationDTOs() {
        // Arrange
        Long userId = 1L;
        Notification notification1 = new Notification("Notification 1", userId);
        Notification notification2 = new Notification("Notification 2", userId);

        NotificationDTO notificationDTO1 = new NotificationDTO(1L, "Notification 1", userId,false);
        NotificationDTO notificationDTO2 = new NotificationDTO(2L, "Notification 2", userId,false);

        when(notificationRepository.findByUserId(userId)).thenReturn(List.of(notification1, notification2));
        when(dtoMapper.toNotificationDTO(notification1)).thenReturn(notificationDTO1);
        when(dtoMapper.toNotificationDTO(notification2)).thenReturn(notificationDTO2);

        // Act
        List<NotificationDTO> result = notificationService.getNotificationsByUserId(userId);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(notificationDTO1, result.get(0));
        assertEquals(notificationDTO2, result.get(1));

        verify(notificationRepository, times(1)).findByUserId(userId);
        verify(dtoMapper, times(1)).toNotificationDTO(notification1);
        verify(dtoMapper, times(1)).toNotificationDTO(notification2);
    }

    @Test
    void getNotificationsByUserId_shouldReturnEmptyListWhenNoNotificationsFound() {
        // Arrange
        Long userId = 1L;
        when(notificationRepository.findByUserId(userId)).thenReturn(List.of());

        // Act
        List<NotificationDTO> result = notificationService.getNotificationsByUserId(userId);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(notificationRepository, times(1)).findByUserId(userId);
        verify(dtoMapper, never()).toNotificationDTO(any());
    }

    @Test
    void createNotification_shouldReturnSavedNotificationDTO() {
        // Arrange
        NotificationDTO inputNotificationDTO = new NotificationDTO(null, "New Notification", 1L,false);
        Notification notification = new Notification("New Notification", 1L);
        Notification savedNotification = new Notification("New Notification", 1L);
        savedNotification.setId(1L);
        NotificationDTO savedNotificationDTO = new NotificationDTO(1L, "New Notification", 1L,false);

        when(dtoMapper.toNotification(inputNotificationDTO)).thenReturn(notification);
        when(notificationRepository.save(notification)).thenReturn(savedNotification);
        when(dtoMapper.toNotificationDTO(savedNotification)).thenReturn(savedNotificationDTO);

        // Act
        NotificationDTO result = notificationService.createNotification(inputNotificationDTO);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("New Notification", result.getContent());
        assertEquals(1L, result.getUserId());

        verify(dtoMapper, times(1)).toNotification(inputNotificationDTO);
        verify(notificationRepository, times(1)).save(notification);
        verify(dtoMapper, times(1)).toNotificationDTO(savedNotification);
    }
}
