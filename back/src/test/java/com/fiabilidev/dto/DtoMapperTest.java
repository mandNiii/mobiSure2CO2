package com.fiabilidev.dto;

import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.dto.contracts.ContractDTO;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.mapper.DtoMapper;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.util.HashSet;

import static org.assertj.core.api.Assertions.assertThat;

public class DtoMapperTest {

    private final DtoMapper dtoMapper = Mappers.getMapper(DtoMapper.class);

    @Test
    void shouldMapAppClientToAppClientDTO() {
        AppClient client = new AppClient();
        client.setId(1L);
        client.setFirstName("John");
        client.setLastName("Doe");
        client.setPhoneNumber("123456789");
        client.setContracts(new HashSet<>());

        AppClientDTO clientDTO = dtoMapper.toAppClientDTO(client);

        assertThat(clientDTO.getId()).isEqualTo(1L);
        assertThat(clientDTO.getFirstName()).isEqualTo("John");
        assertThat(clientDTO.getLastName()).isEqualTo("Doe");
        assertThat(clientDTO.getPhoneNumber()).isEqualTo("123456789");
        assertThat(clientDTO.getContracts()).isEmpty();
    }

    @Test
    void shouldMapContractToContractDTO() {
        Contract contract = new Contract();
        contract.setId(1L);
        contract.setSubscriptionDate(LocalDate.of(2024, 1, 1));
        contract.setExpirationDate(LocalDate.of(2025, 1, 1));
        contract.setAmount(1000.0);
        contract.setCo2Emissions(50.5);
        contract.setCarbonOffsetting(true);

        AppClient client = new AppClient();
        client.setId(2L);
        contract.setClient(client);

        ContractDTO contractDTO = dtoMapper.toContractDTO(contract);

        // we verify that only the client id is mapped to avoid a circular reference
        assertThat(contractDTO.getClientId()).isEqualTo(2L);
        assertThat(contractDTO.getSubscriptionDate()).isEqualTo(LocalDate.of(2024, 1, 1));
        assertThat(contractDTO.getExpirationDate()).isEqualTo(LocalDate.of(2025, 1, 1));
        assertThat(contractDTO.getAmount()).isEqualTo(1000.0);
        assertThat(contractDTO.getCo2Emissions()).isEqualTo(50.5);
    }

    @Test
    void shouldMapAppClientDTOToAppClient() {

        AppClientDTO clientDTO = new AppClientDTO();
        clientDTO.setId(1L);
        clientDTO.setFirstName("Jane");
        clientDTO.setLastName("Smith");
        clientDTO.setPhoneNumber("987654321");

        AppClient client = dtoMapper.toAppClient(clientDTO);

        assertThat(client.getId()).isEqualTo(1L);
        assertThat(client.getFirstName()).isEqualTo("Jane");
        assertThat(client.getLastName()).isEqualTo("Smith");
        assertThat(client.getPhoneNumber()).isEqualTo("987654321");
    }

    @Test
    void shouldMapContractDTOToContract() {

        ContractDTO contractDTO = new ContractDTO();
        contractDTO.setSubscriptionDate(LocalDate.of(2024, 1, 1));
        contractDTO.setExpirationDate(LocalDate.of(2025, 1, 1));
        contractDTO.setAmount(500.0);
        contractDTO.setCo2Emissions(25.0);
        contractDTO.setClientId(3L);

        Contract contract = dtoMapper.toContract(contractDTO);

        assertThat(contract.getSubscriptionDate()).isEqualTo(LocalDate.of(2024, 1, 1));
        assertThat(contract.getExpirationDate()).isEqualTo(LocalDate.of(2025, 1, 1));
        assertThat(contract.getAmount()).isEqualTo(500.0);
        assertThat(contract.getCo2Emissions()).isEqualTo(25.0);
        // We verify that the client has not been mapped to avoid a circular reference
        assertThat(contract.getClient()).isNull();
    }
}
