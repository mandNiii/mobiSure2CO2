package com.fiabilidev.service.email;

import com.fiabilidev.impl.email.EmailSenderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.any;

@ExtendWith(MockitoExtension.class)
public class EmailSenderServiceTest {

    @InjectMocks
    private EmailSenderServiceImpl emailSenderService;

    @Mock
    private JavaMailSender mailSender;

    @BeforeEach
    void setUp() {
        // No additional setup required as MockitoExtension handles it
    }

    @Test
    void testSendTemporaryPasswordEmail() {
        // Arrange
        String to = "test@example.com";
        String temporaryPassword = "tempPassword123";
        doNothing().when(mailSender).send(any(SimpleMailMessage.class));

        // Act
        emailSenderService.sendTemporaryPasswordEmail(to, temporaryPassword);

        // Assert
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
    }
}