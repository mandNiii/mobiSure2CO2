package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.service.users.InternalUserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class InternalUserStrategyTest {

    @Mock
    private InternalUserService internalUserService = mock(InternalUserService.class);

    @Mock
    private DtoMapper dtoMapper = mock(DtoMapper.class);

    private final InternalUserStrategy internalUserStrategy = new InternalUserStrategy(internalUserService, null);

    /**
     * Test pour vérifier que la méthode `toDTO` convertit correctement un `AppInternalUser` en `AppInternalUserDTO`.
     */
    @Test
    void toDTO_shouldConvertAppInternalUserToDTO() {
        // Arrange
        AppInternalUser internalUser = new AppInternalUser("login", "password", "John", "Doe",
                "john.doe@example.com", UserRole.ROLE_INTERNAL_USER, "123 Street", "+123456789");
        AppInternalUserDTO internalUserDTO = new AppInternalUserDTO(1L, "login", "John", "Doe",
                "john.doe@example.com", UserRole.ROLE_INTERNAL_USER, "+123456789", "123 Street", 100L);

        // Mock du mapper pour retourner le DTO attendu
        when(dtoMapper.toAppInternalUserDTO(internalUser)).thenReturn(internalUserDTO);

        // Act
        AppInternalUserDTO result = internalUserStrategy.toDTO(internalUser, dtoMapper);

        // Assert
        assertThat(result).isEqualTo(internalUserDTO); // Vérifie que le résultat correspond au DTO attendu
        verify(dtoMapper, times(1)).toAppInternalUserDTO(internalUser); // Vérifie que le mapper a été appelé une fois
    }

    /**
     * Test pour vérifier que la méthode `updateByAdmin` met à jour un utilisateur interne.
     */
    @Test
    void updateByAdmin_shouldUpdateInternalUserSuccessfully() {
        // Arrange
        AppInternalUser existingUser = new AppInternalUser("login", "password", "John", "Doe",
                "john.doe@example.com", UserRole.ROLE_INTERNAL_USER, "123 Street", "+123456789");
        AppInternalUserDTO updatedData = new AppInternalUserDTO(1L, "login", "Jane", "Smith",
                "jane.smith@example.com", UserRole.ROLE_INTERNAL_USER, "+987654321", "456 New Street", 100L);

        // Mock du service pour retourner l'utilisateur mis à jour
        when(internalUserService.updateByAdmin(existingUser, updatedData)).thenReturn(existingUser);

        // Act
        AppUser result = internalUserStrategy.updateByAdmin(existingUser, updatedData);

        // Assert
        assertThat(result).isEqualTo(existingUser); // Vérifie que le résultat correspond à l'utilisateur mis à jour
        verify(internalUserService, times(1)).updateByAdmin(existingUser, updatedData); // Vérifie que le service a été appelé une fois
    }
}