package com.fiabilidev.dto.contracts;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class AvailableOptionRepositoryDTOTest {

    @Test
    void testAvailableOptionDTO() {
        AvailableOptionDTO availableOptionDTO = new AvailableOptionDTO();

        // Vérifier que l'objet n'est pas nul
        assertThat(availableOptionDTO).isNotNull();
    }

    @Test
    void testGettersAndSetters() {
        AvailableOptionDTO availableOptionDTO = new AvailableOptionDTO();
        Long id = 1L;
        String name = "Nom de l'option";
        String description = "Description de l'option";
        Double basePrice = 100.0;
        Double additionalCo2Emissions = 10.0;
        String coverageDetails = "Détails de la couverture";
        Boolean isActive = true;
        Long contractTemplateId = 2L;

        availableOptionDTO.setId(id);
        availableOptionDTO.setName(name);
        availableOptionDTO.setDescription(description);
        availableOptionDTO.setBasePrice(basePrice);
        availableOptionDTO.setAdditionalCo2Emissions(additionalCo2Emissions);
        availableOptionDTO.setCoverageDetails(coverageDetails);
        availableOptionDTO.setIsActive(isActive);
        availableOptionDTO.setContractTemplateId(contractTemplateId);

        // Vérifier que les valeurs sont correctement définies
        assertThat(availableOptionDTO.getId()).isEqualTo(id);
        assertThat(availableOptionDTO.getName()).isEqualTo(name);
        assertThat(availableOptionDTO.getDescription()).isEqualTo(description);
        assertThat(availableOptionDTO.getBasePrice()).isEqualTo(basePrice);
        assertThat(availableOptionDTO.getAdditionalCo2Emissions()).isEqualTo(additionalCo2Emissions);
        assertThat(availableOptionDTO.getCoverageDetails()).isEqualTo(coverageDetails);
        assertThat(availableOptionDTO.getIsActive()).isEqualTo(isActive);
        assertThat(availableOptionDTO.getContractTemplateId()).isEqualTo(contractTemplateId);
    }

    @Test
    void testDefaultValues() {
        AvailableOptionDTO availableOptionDTO = new AvailableOptionDTO();

        // Vérifier que les valeurs par défaut sont nulles
        assertThat(availableOptionDTO.getId()).isNull();
        assertThat(availableOptionDTO.getName()).isNull();
        assertThat(availableOptionDTO.getDescription()).isNull();
        assertThat(availableOptionDTO.getBasePrice()).isNull();
        assertThat(availableOptionDTO.getAdditionalCo2Emissions()).isNull();
        assertThat(availableOptionDTO.getCoverageDetails()).isNull();
        assertThat(availableOptionDTO.getIsActive()).isNull();
        assertThat(availableOptionDTO.getContractTemplateId()).isNull();
    }

    @Test
    void testEqualsAndHashCode() {
        AvailableOptionDTO availableOptionDTO1 = new AvailableOptionDTO();
        AvailableOptionDTO availableOptionDTO2 = new AvailableOptionDTO();

        availableOptionDTO1.setId(1L);
        availableOptionDTO2.setId(1L);

        // Vérifier que deux objets avec le même id sont égaux
        assertThat(availableOptionDTO1).isEqualTo(availableOptionDTO2);
        assertThat(availableOptionDTO1.hashCode()).isEqualTo(availableOptionDTO2.hashCode());

        availableOptionDTO2.setId(2L);

        // Vérifier que deux objets avec des ids différents ne sont pas égaux
        assertThat(availableOptionDTO1).isNotEqualTo(availableOptionDTO2);
        assertThat(availableOptionDTO1.hashCode()).isNotEqualTo(availableOptionDTO2.hashCode());
    }
}