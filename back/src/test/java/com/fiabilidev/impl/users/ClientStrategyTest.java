package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.service.users.AppClientService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ClientStrategyTest {

    @Mock
    private AppClientService appClientService = mock(AppClientService.class);

    @Mock
    private DtoMapper dtoMapper = mock(DtoMapper.class);

    private final ClientStrategy clientStrategy = new ClientStrategy(appClientService);

    /**
     * Test pour vérifier que la méthode `toDTO` convertit correctement un `AppClient` en `AppClientDTO`.
     */
    @Test
    void toDTO_shouldConvertAppClientToAppClientDTO() {
        // Arrange
        AppClient appClient = new AppClient("client", "password", "John", "Doe", "client@example.com",
                "+123456789", UserRole.ROLE_CLIENT, "123 Client Street");
        AppClientDTO appClientDTO = new AppClientDTO(1L, "client", "John", "Doe", "client@example.com",
                "+123456789", "123 Client Street", UserRole.ROLE_CLIENT);

        when(dtoMapper.toAppClientDTO(appClient)).thenReturn(appClientDTO);

        // Act
        AppClientDTO result = clientStrategy.toDTO(appClient, dtoMapper);

        // Assert
        assertThat(result).isEqualTo(appClientDTO);
    }

    /**
     * Test pour vérifier que la méthode `updateByAdmin` met à jour un client correctement.
     */
    @Test
    void updateByAdmin_shouldUpdateClientSuccessfully() {
        // Arrange
        AppClient existingClient = new AppClient("client", "password", "John", "Doe", "client@example.com",
                "+123456789", UserRole.ROLE_CLIENT, "123 Client Street");
        AppClientDTO updatedData = new AppClientDTO(1L, "client", "Jane", "Smith", "jane.smith@example.com",
                "+987654321", "456 New Street", UserRole.ROLE_CLIENT);

        when(appClientService.updateByAdmin(existingClient, updatedData)).thenReturn(existingClient);

        // Act
        AppUser result = clientStrategy.updateByAdmin(existingClient, updatedData);

        // Assert
        assertThat(result).isEqualTo(existingClient);
        verify(appClientService, times(1)).updateByAdmin(existingClient, updatedData);
    }

    /**
     * Test pour vérifier que la méthode `supports` retourne `true` pour le rôle `ROLE_CLIENT`.
     */
    @Test
    void supports_shouldReturnTrueForClientRole() {
        // Act
        boolean result = clientStrategy.supports(UserRole.ROLE_CLIENT);

        // Assert
        assertThat(result).isTrue();
    }

    /**
     * Test pour vérifier que la méthode `supports` retourne `false` pour un autre rôle.
     */
    @Test
    void supports_shouldReturnFalseForNonClientRole() {
        // Act
        boolean result = clientStrategy.supports(UserRole.ROLE_ADMIN);

        // Assert
        assertThat(result).isFalse();
    }
}