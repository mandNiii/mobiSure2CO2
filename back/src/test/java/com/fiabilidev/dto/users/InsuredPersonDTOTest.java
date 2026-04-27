package com.fiabilidev.dto.users;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class InsuredPersonDTOTest {

    /**
     * Test pour vérifier la sérialisation JSON de la classe InsuredPersonDTO.
     */
    @Test
    void shouldSerializeToJson() throws JsonProcessingException {
        // Arrange
        InsuredPersonDTO insuredPersonDTO = new InsuredPersonDTO();
        insuredPersonDTO.setFirstName("John");
        insuredPersonDTO.setLastName("Doe");
        insuredPersonDTO.setEmail("john.doe@example.com");
        insuredPersonDTO.setAddress("123 Main Street");
        insuredPersonDTO.setPhoneNumber("+123456789");
        insuredPersonDTO.setMainInsured(true);

        ObjectMapper objectMapper = new ObjectMapper();

        // Act
        String json = objectMapper.writeValueAsString(insuredPersonDTO);

        // Assert
        assertThat(json).contains("\"firstName\":\"John\"");
        assertThat(json).contains("\"lastName\":\"Doe\"");
        assertThat(json).contains("\"email\":\"john.doe@example.com\"");
        assertThat(json).contains("\"address\":\"123 Main Street\"");
        assertThat(json).contains("\"phoneNumber\":\"+123456789\"");
        assertThat(json).contains("\"isMainInsured\":true");
    }

    /**
     * Test pour vérifier la désérialisation JSON de la classe InsuredPersonDTO.
     */
    @Test
    void shouldDeserializeFromJson() throws JsonProcessingException {
        // Arrange
        String json = """
                {
                    "firstName": "John",
                    "lastName": "Doe",
                    "email": "john.doe@example.com",
                    "address": "123 Main Street",
                    "phoneNumber": "+123456789",
                    "isMainInsured": true
                }
                """;

        ObjectMapper objectMapper = new ObjectMapper();

        // Act
        InsuredPersonDTO insuredPersonDTO = objectMapper.readValue(json, InsuredPersonDTO.class);

        // Assert
        assertThat(insuredPersonDTO.getFirstName()).isEqualTo("John");
        assertThat(insuredPersonDTO.getLastName()).isEqualTo("Doe");
        assertThat(insuredPersonDTO.getEmail()).isEqualTo("john.doe@example.com");
        assertThat(insuredPersonDTO.getAddress()).isEqualTo("123 Main Street");
        assertThat(insuredPersonDTO.getPhoneNumber()).isEqualTo("+123456789");
        assertThat(insuredPersonDTO.isMainInsured()).isTrue();
    }

    /**
     * Test pour vérifier l'utilisation de la classe dans un scénario métier simulé.
     */
    @Test
    void shouldUseInBusinessLogic() {
        // Arrange
        InsuredPersonDTO insuredPersonDTO = new InsuredPersonDTO();
        insuredPersonDTO.setFirstName("John");
        insuredPersonDTO.setLastName("Doe");
        insuredPersonDTO.setMainInsured(true);

        // Act
        String fullName = insuredPersonDTO.getFirstName() + " " + insuredPersonDTO.getLastName();
        boolean isMainInsured = insuredPersonDTO.isMainInsured();

        // Assert
        assertThat(fullName).isEqualTo("John Doe");
        assertThat(isMainInsured).isTrue();
    }
    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        InsuredPersonDTO insuredPersonDTO = new InsuredPersonDTO();
        String firstName = "John";
        String lastName = "Doe";
        String email = "john.doe@example.com";
        String address = "123 Main Street";
        String phoneNumber = "+123456789";
        boolean isMainInsured = true;

        // Act
        insuredPersonDTO.setFirstName(firstName);
        insuredPersonDTO.setLastName(lastName);
        insuredPersonDTO.setEmail(email);
        insuredPersonDTO.setAddress(address);
        insuredPersonDTO.setPhoneNumber(phoneNumber);
        insuredPersonDTO.setMainInsured(isMainInsured);

        // Assert
        assertThat(insuredPersonDTO.getFirstName()).isEqualTo(firstName);
        assertThat(insuredPersonDTO.getLastName()).isEqualTo(lastName);
        assertThat(insuredPersonDTO.getEmail()).isEqualTo(email);
        assertThat(insuredPersonDTO.getAddress()).isEqualTo(address);
        assertThat(insuredPersonDTO.getPhoneNumber()).isEqualTo(phoneNumber);
        assertThat(insuredPersonDTO.isMainInsured()).isTrue();
    }
}