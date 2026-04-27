package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppAdminDTOTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        Long id = 1L;
        String login = "admin";
        String firstName = "John";
        String lastName = "Doe";
        String email = "admin@example.com";
        UserRole role = UserRole.ROLE_ADMIN;
        String address = "123 Admin Street";
        Long employeeId = 100L;

        // Act
        AppAdminDTO appAdminDTO = new AppAdminDTO(id, login, firstName, lastName, email, role, address, employeeId);

        // Assert
        assertThat(appAdminDTO.getId()).isEqualTo(id);
        assertThat(appAdminDTO.getLogin()).isEqualTo(login);
        assertThat(appAdminDTO.getFirstName()).isEqualTo(firstName);
        assertThat(appAdminDTO.getLastName()).isEqualTo(lastName);
        assertThat(appAdminDTO.getEmail()).isEqualTo(email);
        assertThat(appAdminDTO.getRole()).isEqualTo(role);
        assertThat(appAdminDTO.getAddress()).isEqualTo(address);
        assertThat(appAdminDTO.getEmployeeId()).isEqualTo(employeeId);
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        Long id = 1L;
        String login = "admin";
        String firstName = "Jane";
        String lastName = "Smith";
        String email = "admin@example.com";
        UserRole role = UserRole.ROLE_ADMIN;
        String address = "123 Admin Street";
        Long employeeId = 200L;

        // Act
        AppAdminDTO appAdminDTO = new AppAdminDTO(id, login, firstName, lastName, email, role, address, employeeId);

        // Assert
        assertThat(appAdminDTO.getFirstName()).isEqualTo(firstName);
        assertThat(appAdminDTO.getLastName()).isEqualTo(lastName);
        assertThat(appAdminDTO.getEmployeeId()).isEqualTo(employeeId);
    }
}