package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppEnterpriseRegistrationDTOTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        String login = "enterprise";
        String password = "password";
        String email = "enterprise@example.com";
        String phoneNumber = "+123456789";
        UserRole role = UserRole.ROLE_PARTNER;
        String address = "456 Enterprise Avenue";
        String description = "Enterprise Description";

        // Act
        AppEnterpriseRegistrationDTO registrationDTO = new AppEnterpriseRegistrationDTO(
                login, password, email, phoneNumber, role, address, description);

        // Assert
        assertThat(registrationDTO.getLogin()).isEqualTo(login);
        assertThat(registrationDTO.getPassword()).isEqualTo(password);
        assertThat(registrationDTO.getEmail()).isEqualTo(email);
        assertThat(registrationDTO.getPhoneNumber()).isEqualTo(phoneNumber);
        assertThat(registrationDTO.getRole()).isEqualTo(role);
        assertThat(registrationDTO.getAddress()).isEqualTo(address);
        assertThat(registrationDTO.getDescription()).isEqualTo(description);
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        AppEnterpriseRegistrationDTO registrationDTO = new AppEnterpriseRegistrationDTO();
        String description = "Updated Description";

        // Act
        registrationDTO.setDescription(description);

        // Assert
        assertThat(registrationDTO.getDescription()).isEqualTo(description);
    }
}