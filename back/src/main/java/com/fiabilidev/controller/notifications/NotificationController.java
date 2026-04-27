package com.fiabilidev.controller.notifications;

import com.fiabilidev.dto.notifications.NotificationDTO;
import com.fiabilidev.service.notifications.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;


    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }


    @GetMapping("/user/{userId}")
    public List<NotificationDTO> getNotificationsByUser(@PathVariable Long userId) {
        return notificationService.getNotificationsByUserId(userId);
    }

    @PostMapping("/notifyAllAdvisors")
    public ResponseEntity<String> notifyAllAdvisors(@RequestBody String message) {
        try {
            notificationService.notifyAllAdvisors(message);
            return ResponseEntity.ok("Notification envoyée avec succès à tous les conseillers.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Une erreur s'est produite lors de l'envoi de la notification.");
        }
    }

    @PutMapping("/markAsRead/{userId}")
    public void markNotificationsAsRead(@PathVariable Long userId) {
        notificationService.markNotificationsAsRead(userId);
    }

    @PostMapping("/notifyAppUser/{appUserId}")
    public ResponseEntity<String> notifyAppUser(@PathVariable Long appUserId, @RequestBody String message) {
        try {
            notificationService.notifyAppUser(appUserId, message);
            return ResponseEntity.ok("Notification envoyée avec succès à l'utilisateur de l'application.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Une erreur s'est produite lors de l'envoi de la notification.");
        }
    }
}
