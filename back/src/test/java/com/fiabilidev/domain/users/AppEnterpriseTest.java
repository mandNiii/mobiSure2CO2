package com.fiabilidev.domain.users;

import com.fiabilidev.domain.users.enums.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppEnterpriseTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        String login = "enterprise";
        String password = "password";
        String email = "enterprise@example.com";
        UserRole role = UserRole.ROLE_PARTNER;
        String address = "456 Enterprise Avenue";
        String description = "Enterprise Description";

        // Act
        AppEnterprise appEnterprise = new AppEnterprise(login, password, email, role, address, description);

        // Assert
        assertThat(appEnterprise.getLogin()).isEqualTo(login);
        assertThat(appEnterprise.getPassword()).isEqualTo(password);
        assertThat(appEnterprise.getEmail()).isEqualTo(email);
        assertThat(appEnterprise.getRole()).isEqualTo(role);
        assertThat(appEnterprise.getAddress()).isEqualTo(address);
        assertThat(appEnterprise.getDescription()).isEqualTo(description);
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        AppEnterprise appEnterprise = new AppEnterprise();
        String description = "Updated Description";

        // Act
        appEnterprise.setDescription(description);

        // Assert
        assertThat(appEnterprise.getDescription()).isEqualTo(description);
    }
}