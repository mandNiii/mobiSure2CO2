package com.fiabilidev.dto.contracts;

import com.fiabilidev.domain.contracts.enums.ContractType;
import com.fiabilidev.domain.transportations.TransportationType;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import static org.assertj.core.api.Assertions.assertThat;

public class ContractDTOTest {

    @Test
    void testContractDTO() {
        ContractDTO contractDTO = new ContractDTO();

        // Vérifier que l'objet n'est pas nul
        assertThat(contractDTO).isNotNull();
    }

    @Test
    void testGettersAndSetters() {
        ContractDTO contractDTO = new ContractDTO();
        LocalDate subscriptionDate = LocalDate.now();
        LocalDate expirationDate = LocalDate.now().plusYears(1);
        Double amount = 1000.0;
        ContractType contractType = ContractType.ECO_FRIENDLY;
        TransportationType transportationType = TransportationType.CAR;
        Double co2Emissions = 50.0;
        Boolean carbonOffsetting = true;
        Long clientId = 1L;
        Set<ContractOptionDTO> options = new HashSet<>();
        Set<AssistanceDTO> assistances = new HashSet<>();

        contractDTO.setSubscriptionDate(subscriptionDate);
        contractDTO.setExpirationDate(expirationDate);
        contractDTO.setAmount(amount);
        contractDTO.setType(contractType);
        contractDTO.setTransportationType(transportationType);
        contractDTO.setCo2Emissions(co2Emissions);
        contractDTO.setClientId(clientId);
        contractDTO.setOptions(options);
        contractDTO.setAssistances(assistances);

        // Vérifier que les valeurs sont correctement définies
        assertThat(contractDTO.getSubscriptionDate()).isEqualTo(subscriptionDate);
        assertThat(contractDTO.getExpirationDate()).isEqualTo(expirationDate);
        assertThat(contractDTO.getAmount()).isEqualTo(amount);
        assertThat(contractDTO.getType()).isEqualTo(contractType);
        assertThat(contractDTO.getTransportationType()).isEqualTo(transportationType);
        assertThat(contractDTO.getCo2Emissions()).isEqualTo(co2Emissions);
        assertThat(contractDTO.getClientId()).isEqualTo(clientId);
        assertThat(contractDTO.getOptions()).isEqualTo(options);
        assertThat(contractDTO.getAssistances()).isEqualTo(assistances);
    }

    @Test
    void testDefaultValues() {
        ContractDTO contractDTO = new ContractDTO();

        // Vérifier que les valeurs par défaut sont nulles
        assertThat(contractDTO.getSubscriptionDate()).isNull();
        assertThat(contractDTO.getExpirationDate()).isNull();
        assertThat(contractDTO.getAmount()).isNull();
        assertThat(contractDTO.getType()).isNull();
        assertThat(contractDTO.getCo2Emissions()).isNull();
        assertThat(contractDTO.getClientId()).isNull();
        assertThat(contractDTO.getOptions()).isNull();
        assertThat(contractDTO.getAssistances()).isNull();
    }

    @Test
    void testEqualsAndHashCode() {
        ContractDTO contractDTO1 = new ContractDTO();
        ContractDTO contractDTO2 = new ContractDTO();

        contractDTO1.setClientId(1L);
        contractDTO2.setClientId(1L);

        // Vérifier que deux objets avec le même clientId sont égaux
        assertThat(contractDTO1).isEqualTo(contractDTO2);
        assertThat(contractDTO1.hashCode()).isEqualTo(contractDTO2.hashCode());

        contractDTO2.setClientId(2L);

        // Vérifier que deux objets avec des clientIds différents ne sont pas égaux
        assertThat(contractDTO1).isNotEqualTo(contractDTO2);
        assertThat(contractDTO1.hashCode()).isNotEqualTo(contractDTO2.hashCode());
    }
}