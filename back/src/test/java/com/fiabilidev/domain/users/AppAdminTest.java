package com.fiabilidev.domain.users;

import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.utils.HashUtil;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppAdminTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        String login = "admin";
        String password = "password";
        String firstName = "John";
        String lastName = "Doe";
        String email = "admin@example.com";
        UserRole role = UserRole.ROLE_ADMIN;
        String address = "123 Admin Street";
        String phoneNumber = "+123456789";

        // Act
        AppAdmin appAdmin = new AppAdmin(login, password, firstName, lastName, email, role, address, phoneNumber);

        // Assert
        assertThat(appAdmin.getLogin()).isEqualTo(login);
        assertThat(appAdmin.getPassword()).isEqualTo(password);
        assertThat(appAdmin.getFirstName()).isEqualTo(firstName);
        assertThat(appAdmin.getLastName()).isEqualTo(lastName);
        assertThat(appAdmin.getEmail()).isEqualTo(email);
        assertThat(appAdmin.getRole()).isEqualTo(role);
        assertThat(appAdmin.getAddress()).isEqualTo(address);
        assertThat(appAdmin.getPhoneNumber()).isEqualTo(phoneNumber);
        assertThat(appAdmin.getEmployeeId()).isEqualTo(HashUtil.generateEmployeeId(login, email));
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        AppAdmin appAdmin = new AppAdmin();
        String firstName = "Jane";
        String lastName = "Smith";

        // Act
        appAdmin.setFirstName(firstName);
        appAdmin.setLastName(lastName);

        // Assert
        assertThat(appAdmin.getFirstName()).isEqualTo(firstName);
        assertThat(appAdmin.getLastName()).isEqualTo(lastName);
    }
}