package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.service.email.EmailSenderService;
import com.fiabilidev.utils.GenerateTempPasswordUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.openMocks;

class PasswordResetServiceImplTest {

    @Mock
    private AppUserRepository appUserRepository;

    @Mock
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Mock
    private EmailSenderService emailSenderService;

    @InjectMocks
    private PasswordResetServiceImpl passwordResetService;

    @BeforeEach
    void setUp() {
        openMocks(this);
    }

    /**
     * Test pour vérifier que le mot de passe est réinitialisé avec succès.
     */
    @Test
    void resetPassword_shouldResetPasswordSuccessfully() {
        // Arrange
        String userEmail = "test@example.com";
        AppUser user = new AppUser(); // Utilisation d'une instance réelle au lieu d'un mock
        user.setEmail(userEmail);
        String tempPassword = "temp123";

        when(appUserRepository.findAppUserByEmail(userEmail)).thenReturn(user);
        when(bCryptPasswordEncoder.encode(tempPassword)).thenReturn("hashedTemp123");

        try (MockedStatic<GenerateTempPasswordUtil> mockedStatic = mockStatic(GenerateTempPasswordUtil.class)) {
            mockedStatic.when(GenerateTempPasswordUtil::generateRandomPassword).thenReturn(tempPassword);

            // Act
            passwordResetService.resetPassword(userEmail);

            // Assert
            assertThat(user.getPassword()).isEqualTo("hashedTemp123"); // Vérifie que le mot de passe a été mis à jour
            assertThat(user.isHasToChangePassword()).isTrue(); // Vérifie que le flag hasToChangePassword est défini
            verify(emailSenderService, times(1)).sendTemporaryPasswordEmail(userEmail, tempPassword);
            verify(appUserRepository, times(1)).save(user); // Vérifie que l'utilisateur a été sauvegardé
        }
    }
    /**
     * Test pour vérifier qu'aucune action n'est effectuée si l'utilisateur n'existe pas.
     */
    @Test
    void resetPassword_shouldDoNothingWhenUserNotFound() {
        // Arrange
        String userEmail = "nonexistent@example.com";

        when(appUserRepository.findAppUserByEmail(userEmail)).thenReturn(null);

        // Act
        passwordResetService.resetPassword(userEmail);

        // Assert
        verify(emailSenderService, never()).sendTemporaryPasswordEmail(anyString(), anyString());
        verify(appUserRepository, never()).save(any());
    }
}