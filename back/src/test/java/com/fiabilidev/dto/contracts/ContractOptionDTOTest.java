package com.fiabilidev.dto.contracts;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class ContractOptionDTOTest {

    @Test
    void testContractOptionDTO() {
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();

        // Vérifier que l'objet n'est pas nul
        assertThat(contractOptionDTO).isNotNull();
    }

    @Test
    void testGettersAndSetters() {
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        String name = "Option Name";
        String description = "Option Description";
        Double additionalFee = 50.0;

        contractOptionDTO.setName(name);
        contractOptionDTO.setDescription(description);

        // Vérifier que les valeurs sont correctement définies
        assertThat(contractOptionDTO.getName()).isEqualTo(name);
        assertThat(contractOptionDTO.getDescription()).isEqualTo(description);
    }

    @Test
    void testDefaultValues() {
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();

        // Vérifier que les valeurs par défaut sont nulles
        assertThat(contractOptionDTO.getName()).isNull();
        assertThat(contractOptionDTO.getDescription()).isNull();
    }

    @Test
    void testEqualsAndHashCode() {
        ContractOptionDTO contractOptionDTO1 = new ContractOptionDTO();
        ContractOptionDTO contractOptionDTO2 = new ContractOptionDTO();

        contractOptionDTO1.setName("Option Name");
        contractOptionDTO2.setName("Option Name");

        // Vérifier que deux objets avec le même nom sont égaux
        assertThat(contractOptionDTO1).isEqualTo(contractOptionDTO2);
        assertThat(contractOptionDTO1.hashCode()).isEqualTo(contractOptionDTO2.hashCode());

        contractOptionDTO2.setName("Different Option Name");

        // Vérifier que deux objets avec des noms différents ne sont pas égaux
        assertThat(contractOptionDTO1).isNotEqualTo(contractOptionDTO2);
        assertThat(contractOptionDTO1.hashCode()).isNotEqualTo(contractOptionDTO2.hashCode());
    }
}