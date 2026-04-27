package com.fiabilidev.controller.notifications;

import com.fiabilidev.dto.notifications.NotificationDTO;
import com.fiabilidev.service.notifications.NotificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class NotificationControllerTest {

    private NotificationService notificationService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        notificationService = Mockito.mock(NotificationService.class);
        NotificationController notificationController = new NotificationController(notificationService);
        mockMvc = MockMvcBuilders.standaloneSetup(notificationController).build();
    }

    @Test
    void testGetNotificationsByUser_Success() throws Exception {
        // Arrange
        Long userId = 1L;

        NotificationDTO notification1 = new NotificationDTO(1L, "You have a new message", userId, false);
        NotificationDTO notification2 = new NotificationDTO(2L, "Don't forget your meeting at 3 PM", userId, false);
        List<NotificationDTO> notifications = Arrays.asList(notification1, notification2);

        when(notificationService.getNotificationsByUserId(userId)).thenReturn(notifications);

        // Act & Assert
        mockMvc.perform(get("/api/notifications/user/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].content").value("You have a new message"))
                .andExpect(jsonPath("$[0].userId").value(userId))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].content").value("Don't forget your meeting at 3 PM"))
                .andExpect(jsonPath("$[1].userId").value(userId));

        verify(notificationService, times(1)).getNotificationsByUserId(userId);
    }

    @Test
    void testGetNotificationsByUser_NoNotifications() throws Exception {
        // Arrange
        Long userId = 1L;

        when(notificationService.getNotificationsByUserId(userId)).thenReturn(List.of());

        // Act & Assert
        mockMvc.perform(get("/api/notifications/user/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(0));

        verify(notificationService, times(1)).getNotificationsByUserId(userId);
    }

    /*@Test
    void testNotifyAllAdvisors_Success() throws Exception {
        // Arrange
        String message = "Important update for all advisors.";
        doNothing().when(notificationService).notifyAllAdvisors(message);

        // Act & Assert
        mockMvc.perform(post("/api/notifications/notifyAllAdvisors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"" + message + "\""))
                .andExpect(status().isOk())
                .andExpect(content().string("Notification envoyée avec succès à tous les conseillers."));

        verify(notificationService, times(1)).notifyAllAdvisors(message);
    }

    @Test
    void testNotifyAllAdvisors_Failure() throws Exception {
        // Arrange
        String message = "Important update for all advisors.";
        doThrow(new RuntimeException("Error sending notifications")).when(notificationService).notifyAllAdvisors(message);

        // Act & Assert
        mockMvc.perform(post("/api/notifications/notifyAllAdvisors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"" + message + "\""))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("Une erreur s'est produite lors de l'envoi de la notification."));

        verify(notificationService, times(1)).notifyAllAdvisors(message);
    }*/

    @Test
    void testMarkNotificationsAsRead_Success() throws Exception {
        // Arrange
        Long userId = 1L;
        doNothing().when(notificationService).markNotificationsAsRead(userId);

        // Act & Assert
        mockMvc.perform(put("/api/notifications/markAsRead/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        verify(notificationService, times(1)).markNotificationsAsRead(userId);
    }
}
