package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppClientDTO;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppClientServiceImplTest {

    private final AppClientServiceImpl appClientService = new AppClientServiceImpl();

    /**
     * Test pour vérifier que la méthode `updateByAdmin` met à jour les informations d'un client.
     */
    @Test
    void updateByAdmin_shouldUpdateClientDetails() {
        // Arrange
        AppClient existingClient = new AppClient("client", "password", "John", "Doe", "client@example.com",
                "+123456789", UserRole.ROLE_CLIENT, "123 Client Street");
        AppClientDTO updatedData = new AppClientDTO(1L, "client", "Jane", "Smith", "jane.smith@example.com",
                "+987654321", "456 New Street", UserRole.ROLE_CLIENT);

        // Act
        AppClient result = appClientService.updateByAdmin(existingClient, updatedData);

        // Assert
        assertThat(result.getFirstName()).isEqualTo("Jane");
        assertThat(result.getLastName()).isEqualTo("Smith");
        assertThat(result.getEmail()).isEqualTo("jane.smith@example.com");
        assertThat(result.getPhoneNumber()).isEqualTo("+987654321");
        assertThat(result.getAddress()).isEqualTo("456 New Street");
    }
}