package com.fiabilidev.dto.contracts;

import com.fiabilidev.domain.transportations.TransportationType;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public class ContractTemplateDTOTest {

    @Test
    void testContractTemplateDTO() {
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();

        // Vérifier que l'objet n'est pas nul
        assertThat(contractTemplateDTO).isNotNull();
    }

    @Test
    void testGettersAndSetters() {
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        Long id = 1L;
        String name = "Template Name";
        String description = "Template Description";
        Double basePrice = 1000.0;
        Double baseCo2Emissions = 50.0;
        TransportationType transportationType = TransportationType.CAR;
        List<AvailableOptionDTO> availableOptions = new ArrayList<>();

        contractTemplateDTO.setId(id);
        contractTemplateDTO.setName(name);
        contractTemplateDTO.setDescription(description);
        contractTemplateDTO.setBasePrice(basePrice);
        contractTemplateDTO.setBaseCo2Emissions(baseCo2Emissions);
        contractTemplateDTO.setTransportationType(transportationType);
        contractTemplateDTO.setAvailableOptions(availableOptions);

        // Vérifier que les valeurs sont correctement définies
        assertThat(contractTemplateDTO.getId()).isEqualTo(id);
        assertThat(contractTemplateDTO.getName()).isEqualTo(name);
        assertThat(contractTemplateDTO.getDescription()).isEqualTo(description);
        assertThat(contractTemplateDTO.getBasePrice()).isEqualTo(basePrice);
        assertThat(contractTemplateDTO.getBaseCo2Emissions()).isEqualTo(baseCo2Emissions);
        assertThat(contractTemplateDTO.getTransportationType()).isEqualTo(transportationType);
        assertThat(contractTemplateDTO.getAvailableOptions()).isEqualTo(availableOptions);
    }

    @Test
    void testDefaultValues() {
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();

        // Vérifier que les valeurs par défaut sont nulles
        assertThat(contractTemplateDTO.getId()).isNull();
        assertThat(contractTemplateDTO.getName()).isNull();
        assertThat(contractTemplateDTO.getDescription()).isNull();
        assertThat(contractTemplateDTO.getBasePrice()).isNull();
        assertThat(contractTemplateDTO.getBaseCo2Emissions()).isNull();
        assertThat(contractTemplateDTO.getTransportationType()).isNull();
        assertThat(contractTemplateDTO.getAvailableOptions()).isNull();
    }

    @Test
    void testEqualsAndHashCode() {
        ContractTemplateDTO contractTemplateDTO1 = new ContractTemplateDTO();
        ContractTemplateDTO contractTemplateDTO2 = new ContractTemplateDTO();

        contractTemplateDTO1.setId(1L);
        contractTemplateDTO2.setId(1L);

        // Vérifier que deux objets avec le même id sont égaux
        assertThat(contractTemplateDTO1).isEqualTo(contractTemplateDTO2);
        assertThat(contractTemplateDTO1.hashCode()).isEqualTo(contractTemplateDTO2.hashCode());

        contractTemplateDTO2.setId(2L);

        // Vérifier que deux objets avec des ids différents ne sont pas égaux
        assertThat(contractTemplateDTO1).isNotEqualTo(contractTemplateDTO2);
        assertThat(contractTemplateDTO1.hashCode()).isNotEqualTo(contractTemplateDTO2.hashCode());
    }
}