package com.fiabilidev.impl;

import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.impl.users.AppAdminServiceImpl;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.users.AppUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AppAdminServiceImplTest {

    @Mock
    private AppUserRepository appUserRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private AppAdminServiceImpl appAdminService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test de la méthode getAllInternalUsers().
     * Vérifie que seuls les utilisateurs internes (ROLE_INTERNAL_USER) sont retournés.
     */
    @Test
    void getAllInternalUsers_shouldReturnOnlyInternalUsers() {
        // Arrange
        AppInternalUser internalUser1 = new AppInternalUser();
        internalUser1.setId(1L); // Définir un ID pour éviter NullPointerException
        internalUser1.setRole(UserRole.ROLE_INTERNAL_USER);

        AppInternalUser internalUser2 = new AppInternalUser();
        internalUser2.setId(2L); // Définir un ID pour éviter NullPointerException
        internalUser2.setRole(UserRole.ROLE_INTERNAL_USER);

        AppInternalUserDTO internalUserDTO1 = new AppInternalUserDTO(
                1L, "login1", "FirstName1", "LastName1", "email1@mail.com",
                UserRole.ROLE_INTERNAL_USER, "123456789", "Address1", 100L
        );
        AppInternalUserDTO internalUserDTO2 = new AppInternalUserDTO(
                2L, "login2", "FirstName2", "LastName2", "email2@mail.com",
                UserRole.ROLE_INTERNAL_USER, "987654321", "Address2", 200L
        );

        when(appUserRepository.findAll()).thenReturn(List.of(internalUser1, internalUser2));
        when(dtoMapper.toAppInternalUserDTO(internalUser1)).thenReturn(internalUserDTO1);
        when(dtoMapper.toAppInternalUserDTO(internalUser2)).thenReturn(internalUserDTO2);

        // Act
        List<AppInternalUserDTO> result = appAdminService.getAllInternalUsers();

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(2, result.size(), "The result should contain 2 internal users");
        assertEquals(internalUserDTO1, result.get(0), "The first internal user should match");
        assertEquals(internalUserDTO2, result.get(1), "The second internal user should match");

        verify(appUserRepository, times(1)).findAll();
        verify(dtoMapper, times(1)).toAppInternalUserDTO(internalUser1);
        verify(dtoMapper, times(1)).toAppInternalUserDTO(internalUser2);
    }

    /**
     * Test de la méthode getInternalUserById(Long id).
     * Vérifie que l'utilisateur interne est correctement retourné pour un ID valide.
     */
    @Test
    void getInternalUserById_shouldReturnInternalUserForValidId() {
        // Arrange
        Long validId = 1L;
        AppInternalUser internalUser = new AppInternalUser();
        AppInternalUserDTO internalUserDTO = new AppInternalUserDTO(
                validId, "login1", "FirstName1", "LastName1", "email1@mail.com",
                UserRole.ROLE_INTERNAL_USER, "123456789", "Address1", 100L
        );

        when(appUserRepository.findById(validId)).thenReturn(Optional.of(internalUser));
        when(dtoMapper.toAppInternalUserDTO(internalUser)).thenReturn(internalUserDTO);

        // Act
        AppInternalUserDTO result = appAdminService.getInternalUserById(validId);

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(internalUserDTO, result, "The returned internal user should match");

        verify(appUserRepository, times(1)).findById(validId);
        verify(dtoMapper, times(1)).toAppInternalUserDTO(internalUser);
    }

    /**
     * Test de la méthode getInternalUserById(Long id).
     * Vérifie qu'une exception est levée pour un ID invalide.
     */
    @Test
    void getInternalUserById_shouldThrowExceptionForInvalidId() {
        // Arrange
        Long invalidId = 999L;

        when(appUserRepository.findById(invalidId)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> appAdminService.getInternalUserById(invalidId),
                "An exception should be thrown for an invalid ID");

        assertEquals("Utilisateur introuvable", exception.getMessage(), "The exception message should match");

        verify(appUserRepository, times(1)).findById(invalidId);
        verify(dtoMapper, never()).toAppInternalUserDTO(any());
    }
}