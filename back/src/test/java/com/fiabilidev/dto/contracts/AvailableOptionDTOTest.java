package com.fiabilidev.dto.contracts;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AvailableOptionDTOTest {

    @Test
    void testGettersAndSetters() {
        // Arrange
        AvailableOptionDTO dto = new AvailableOptionDTO();
        Long id = 1L;
        String name = "Option Name";
        String description = "Option Description";
        Double basePrice = 100.0;
        Double additionalCo2Emissions = 10.0;

        // Act
        dto.setId(id);
        dto.setName(name);
        dto.setDescription(description);
        dto.setBasePrice(basePrice);
        dto.setAdditionalCo2Emissions(additionalCo2Emissions);

        // Assert
        assertThat(dto.getId()).isEqualTo(id);
        assertThat(dto.getName()).isEqualTo(name);
        assertThat(dto.getDescription()).isEqualTo(description);
        assertThat(dto.getBasePrice()).isEqualTo(basePrice);
        assertThat(dto.getAdditionalCo2Emissions()).isEqualTo(additionalCo2Emissions);
    }

    @Test
    void testEqualsAndHashCode() {
        // Arrange
        AvailableOptionDTO dto1 = new AvailableOptionDTO();
        AvailableOptionDTO dto2 = new AvailableOptionDTO();
        dto1.setId(1L);
        dto2.setId(1L);

        // Assert
        assertThat(dto1).isEqualTo(dto2);
        assertThat(dto1.hashCode()).isEqualTo(dto2.hashCode());

        dto2.setId(2L);
        assertThat(dto1).isNotEqualTo(dto2);
        assertThat(dto1.hashCode()).isNotEqualTo(dto2.hashCode());
    }
}