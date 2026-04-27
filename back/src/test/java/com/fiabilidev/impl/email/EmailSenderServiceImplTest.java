package com.fiabilidev.impl.email;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Classe de test pour `EmailSenderServiceImpl`.
 * Ces tests vérifient que les emails sont correctement configurés et envoyés.
 */
class EmailSenderServiceImplTest {

    @Mock
    private JavaMailSender mailSender; // Mock du composant JavaMailSender

    @InjectMocks
    private EmailSenderServiceImpl emailSenderService; // Classe testée

    @BeforeEach
    void setUp() {
        // Initialisation des mocks avec Mockito
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test pour vérifier que l'email de réinitialisation de mot de passe est correctement envoyé.
     */
    @Test
    void sendTemporaryPasswordEmail_shouldSendEmailSuccessfully() {
        // Arrange
        String to = "test@example.com"; // Adresse email du destinataire
        String temporaryPassword = "tempPassword123"; // Mot de passe temporaire

        // Act
        emailSenderService.sendTemporaryPasswordEmail(to, temporaryPassword);

        // Assert
        // Vérifie que la méthode `send` de JavaMailSender a été appelée avec un SimpleMailMessage
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }

}