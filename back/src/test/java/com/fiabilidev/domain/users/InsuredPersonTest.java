package com.fiabilidev.domain.users;

import com.fiabilidev.domain.contracts.Contract;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class InsuredPersonTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        String firstName = "John";
        String lastName = "Doe";
        String email = "john.doe@example.com";
        String phoneNumber = "+123456789";
        boolean isMainInsured = true;
        Contract contract = new Contract();

        // Act
        InsuredPerson insuredPerson = new InsuredPerson(firstName, lastName, email, phoneNumber, isMainInsured, contract);

        // Assert
        assertThat(insuredPerson.getFirstName()).isEqualTo(firstName);
        assertThat(insuredPerson.getLastName()).isEqualTo(lastName);
        assertThat(insuredPerson.getEmail()).isEqualTo(email);
        assertThat(insuredPerson.getPhoneNumber()).isEqualTo(phoneNumber);
        assertThat(insuredPerson.isMainInsured()).isTrue();
        assertThat(insuredPerson.getContract()).isEqualTo(contract);
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        InsuredPerson insuredPerson = new InsuredPerson();
        String firstName = "Jane";
        String lastName = "Smith";
        String email = "jane.smith@example.com";
        String phoneNumber = "+987654321";
        boolean isMainInsured = false;
        Contract contract = new Contract();

        // Act
        insuredPerson.setFirstName(firstName);
        insuredPerson.setLastName(lastName);
        insuredPerson.setEmail(email);
        insuredPerson.setPhoneNumber(phoneNumber);
        insuredPerson.setMainInsured(isMainInsured);
        insuredPerson.setContract(contract);

        // Assert
        assertThat(insuredPerson.getFirstName()).isEqualTo(firstName);
        assertThat(insuredPerson.getLastName()).isEqualTo(lastName);
        assertThat(insuredPerson.getEmail()).isEqualTo(email);
        assertThat(insuredPerson.getPhoneNumber()).isEqualTo(phoneNumber);
        assertThat(insuredPerson.isMainInsured()).isFalse();
        assertThat(insuredPerson.getContract()).isEqualTo(contract);
    }

    /**
     * Test pour vérifier que la relation avec Contract est correctement définie.
     */
    @Test
    void contractRelation_shouldBeSetCorrectly() {
        // Arrange
        Contract contract = new Contract();
        InsuredPerson insuredPerson = new InsuredPerson();

        // Act
        insuredPerson.setContract(contract);

        // Assert
        assertThat(insuredPerson.getContract()).isEqualTo(contract);
    }

    /**
     * Test pour vérifier que le constructeur par défaut initialise les champs à null ou à leurs valeurs par défaut.
     */
    @Test
    void defaultConstructor_shouldInitializeFieldsToDefaultValues() {
        // Act
        InsuredPerson insuredPerson = new InsuredPerson();

        // Assert
        assertThat(insuredPerson.getId()).isNull();
        assertThat(insuredPerson.getFirstName()).isNull();
        assertThat(insuredPerson.getLastName()).isNull();
        assertThat(insuredPerson.getEmail()).isNull();
        assertThat(insuredPerson.getPhoneNumber()).isNull();
        assertThat(insuredPerson.isMainInsured()).isFalse();
        assertThat(insuredPerson.getContract()).isNull();
    }
}