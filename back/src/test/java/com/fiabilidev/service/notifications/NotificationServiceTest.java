package com.fiabilidev.service.notifications;

import com.fiabilidev.domain.notifications.Notification;
import com.fiabilidev.dto.notifications.NotificationDTO;
import com.fiabilidev.impl.notifications.NotificationServiceImpl;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.notifications.NotificationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    @InjectMocks
    private NotificationServiceImpl notificationService; // Classe testée

    @Mock
    private NotificationRepository notificationRepository; // Dépendance mockée

    @Mock
    private DtoMapper dtoMapper; // Mock pour le mapper entre Notification et NotificationDTO

    private Notification notification;
    private NotificationDTO notificationDTO;

    @BeforeEach
    void setUp() {
        // Initialisation d'une entité Notification
        notification = new Notification();
        notification.setId(1L);
        notification.setUserId(123L);
        notification.setContent("Test notification");

        // Initialisation d'un DTO NotificationDTO
        notificationDTO = new NotificationDTO();
        notificationDTO.setId(1L);
        notificationDTO.setUserId(123L);
        notificationDTO.setContent("Test notification");
    }

    @Test
    void testGetNotificationsByUserId() {
        // Arrange: Simulation du comportement du repository et du mapper
        when(notificationRepository.findByUserId(123L)).thenReturn(Arrays.asList(notification));
        when(dtoMapper.toNotificationDTO(notification)).thenReturn(notificationDTO);

        // Act: Appel de la méthode à tester
        List<NotificationDTO> result = notificationService.getNotificationsByUserId(123L);

        // Assert: Vérification des résultats
        assertNotNull(result); // Vérifie que le résultat n'est pas null
        assertEquals(1, result.size()); // Vérifie que la liste contient 1 élément
        assertEquals(notificationDTO.getId(), result.get(0).getId()); // Vérifie l'ID
        assertEquals(notificationDTO.getUserId(), result.get(0).getUserId()); // Vérifie le userId
        assertEquals(notificationDTO.getContent(), result.get(0).getContent()); // Vérifie le contenu
        verify(notificationRepository, times(1)).findByUserId(123L); // Vérifie que la méthode est appelée une fois
        verify(dtoMapper, times(1)).toNotificationDTO(notification); // Vérifie que le mapping est bien fait
    }

    @Test
    void testCreateNotification() {
        // Arrange: Simulation du comportement du repository et du mapper
        when(dtoMapper.toNotification(notificationDTO)).thenReturn(notification);
        when(notificationRepository.save(notification)).thenReturn(notification);
        when(dtoMapper.toNotificationDTO(notification)).thenReturn(notificationDTO);

        // Act: Appel de la méthode à tester
        NotificationDTO result = notificationService.createNotification(notificationDTO);

        // Assert: Vérification des résultats
        assertNotNull(result); // Vérifie que le résultat n'est pas null
        assertEquals(notificationDTO.getId(), result.getId()); // Vérifie l'ID
        assertEquals(notificationDTO.getUserId(), result.getUserId()); // Vérifie le userId
        assertEquals(notificationDTO.getContent(), result.getContent()); // Vérifie le contenu
        verify(dtoMapper, times(1)).toNotification(notificationDTO); // Vérifie que le DTO est transformé en Notification
        verify(notificationRepository, times(1)).save(notification); // Vérifie que save est appelée une fois
        verify(dtoMapper, times(1)).toNotificationDTO(notification); // Vérifie que la Notification est transformée en DTO
    }
}
