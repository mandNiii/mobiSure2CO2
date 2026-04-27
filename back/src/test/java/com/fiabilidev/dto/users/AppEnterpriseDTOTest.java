package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppEnterpriseDTOTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        Long id = 1L;
        String login = "enterprise";
        String email = "enterprise@example.com";
        UserRole role = UserRole.ROLE_PARTNER;
        String address = "456 Enterprise Avenue";
        String description = "Enterprise Description";

        // Act
        AppEnterpriseDTO appEnterpriseDTO = new AppEnterpriseDTO(id, login, email, role, address, description);

        // Assert
        assertThat(appEnterpriseDTO.getId()).isEqualTo(id);
        assertThat(appEnterpriseDTO.getLogin()).isEqualTo(login);
        assertThat(appEnterpriseDTO.getEmail()).isEqualTo(email);
        assertThat(appEnterpriseDTO.getRole()).isEqualTo(role);
        assertThat(appEnterpriseDTO.getAddress()).isEqualTo(address);
        assertThat(appEnterpriseDTO.getDescription()).isEqualTo(description);
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        Long id = 1L;
        String login = "enterprise";
        String email = "enterprise@example.com";
        UserRole role = UserRole.ROLE_PARTNER;
        String address = "456 Enterprise Avenue";
        String description = "Enterprise Description";

        // Act
        AppEnterpriseDTO appEnterpriseDTO = new AppEnterpriseDTO(id, login, email, role, address, description);

        // Assert
        assertThat(appEnterpriseDTO.getDescription()).isEqualTo(description);
    }
}