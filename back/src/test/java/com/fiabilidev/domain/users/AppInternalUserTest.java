package com.fiabilidev.domain.users;

import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.utils.HashUtil;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppInternalUserTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        String login = "internalUser";
        String password = "password";
        String firstName = "Alice";
        String lastName = "Johnson";
        String email = "internal@example.com";
        UserRole role = UserRole.ROLE_INTERNAL_USER;
        String address = "789 Internal Road";
        String phoneNumber = "+987654321";

        // Act
        AppInternalUser appInternalUser = new AppInternalUser(login, password, firstName, lastName, email, role, address, phoneNumber);

        // Assert
        assertThat(appInternalUser.getLogin()).isEqualTo(login);
        assertThat(appInternalUser.getPassword()).isEqualTo(password);
        assertThat(appInternalUser.getFirstName()).isEqualTo(firstName);
        assertThat(appInternalUser.getLastName()).isEqualTo(lastName);
        assertThat(appInternalUser.getEmail()).isEqualTo(email);
        assertThat(appInternalUser.getRole()).isEqualTo(role);
        assertThat(appInternalUser.getAddress()).isEqualTo(address);
        assertThat(appInternalUser.getPhoneNumber()).isEqualTo(phoneNumber);
        assertThat(appInternalUser.getEmployeeId()).isEqualTo(HashUtil.generateEmployeeId(login, email));
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        AppInternalUser appInternalUser = new AppInternalUser();
        String firstName = "Bob";
        String lastName = "Brown";

        // Act
        appInternalUser.setFirstName(firstName);
        appInternalUser.setLastName(lastName);

        // Assert
        assertThat(appInternalUser.getFirstName()).isEqualTo(firstName);
        assertThat(appInternalUser.getLastName()).isEqualTo(lastName);
    }
}