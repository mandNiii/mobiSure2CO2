package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.contracts.ContractOption;
import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.domain.contracts.enums.ContractStatus;
import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.ContractDTO;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.ContractOptionRepository;
import com.fiabilidev.repository.contracts.ContractRepository;
import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import com.fiabilidev.repository.users.AppUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ContractServiceImplTest {

    @Mock
    private ContractRepository contractRepository;

    @Mock
    private ContractTemplateRepository contractTemplateRepository;

    @Mock
    private AppUserRepository appClientRepository;

    @Mock
    private ContractOptionRepository contractOptionRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private ContractServiceImpl contractService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test pour vérifier la création d'un contrat.
     */
    @Test
    void createContract_shouldCreateSuccessfully() {
        // Arrange
        ContractDTO contractDTO = new ContractDTO();
        Contract contract = new Contract();
        when(dtoMapper.toContract(contractDTO)).thenReturn(contract);
        when(contractRepository.save(contract)).thenReturn(contract);
        when(dtoMapper.toContractDTO(contract)).thenReturn(contractDTO);

        // Act
        ContractDTO result = contractService.createContract(contractDTO);

        // Assert
        assertNotNull(result);
        assertEquals(contractDTO, result);
        verify(contractRepository, times(1)).save(contract);
    }

    /**
     * Test pour vérifier l'abonnement à un contrat.
     */
    @Test
    void subscribeToContract_shouldSubscribeSuccessfully() {
        // Arrange
        Long contractTemplateId = 1L;
        Long clientId = 1L;
        ContractTemplate template = new ContractTemplate();
        template.setBasePrice(100.0);
        template.setBaseCo2Emissions(50.0);
        AppClient client = new AppClient();
        Contract contract = new Contract();
        ContractDTO contractDTO = new ContractDTO();

        when(contractTemplateRepository.findById(contractTemplateId)).thenReturn(Optional.of(template));
        when(appClientRepository.findById(clientId)).thenReturn(Optional.of(client));
        when(contractRepository.save(any())).thenReturn(contract);
        when(dtoMapper.toContractDTO(contract)).thenReturn(contractDTO);

        // Act
        ContractDTO result = contractService.subscribeToContract(contractTemplateId, clientId);

        // Assert
        assertNotNull(result);
        assertEquals(contractDTO, result);
        verify(contractRepository, times(1)).save(any());
    }

    /**
     * Test pour récupérer les contrats d'un client.
     */
    @Test
    void getContractsByClient_shouldReturnContracts() {
        // Arrange
        Long clientId = 1L;
        Contract contract = new Contract();
        ContractDTO contractDTO = new ContractDTO();
        when(contractRepository.findByClientId(clientId)).thenReturn(Collections.singletonList(contract));
        when(dtoMapper.toContractDTO(contract)).thenReturn(contractDTO);

        // Act
        List<ContractDTO> result = contractService.getContractsByClient(clientId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(contractDTO, result.get(0));
    }

    /**
     * Test pour récupérer un contrat par son numéro de référence.
     */
    @Test
    void getContractByReferenceNumber_shouldReturnContract() {
        // Arrange
        String referenceNumber = "REF123";
        Contract contract = new Contract();
        ContractDTO contractDTO = new ContractDTO();
        when(contractRepository.findByReferenceNumber(referenceNumber)).thenReturn(Optional.of(contract));
        when(dtoMapper.toContractDTO(contract)).thenReturn(contractDTO);

        // Act
        Optional<ContractDTO> result = contractService.getContractByReferenceNumber(referenceNumber);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(contractDTO, result.get());
    }

    /**
     * Test pour annuler un contrat.
     */
    @Test
    void cancelContract_shouldCancelSuccessfully() {
        // Arrange
        String referenceNumber = "REF123";
        Contract contract = new Contract();
        when(contractRepository.findByReferenceNumber(referenceNumber)).thenReturn(Optional.of(contract));

        // Act
        contractService.cancelContract(referenceNumber);

        // Assert
        assertEquals(ContractStatus.CANCELED, contract.getStatus());
        verify(contractRepository, times(1)).save(contract);
    }

    /**
     * Test pour ajouter une option à un contrat.
     */
    @Test
    void addContractOption_shouldAddOptionSuccessfully() {
        // Arrange
        Long contractId = 1L;
        ContractOptionDTO optionDTO = new ContractOptionDTO();
        Contract contract = new Contract();
        ContractOption option = new ContractOption();
        when(contractRepository.findById(contractId)).thenReturn(Optional.of(contract));
        when(dtoMapper.toContractOption(optionDTO)).thenReturn(option);
        when(contractOptionRepository.save(option)).thenReturn(option);
        when(dtoMapper.toContractOptionDTO(option)).thenReturn(optionDTO);

        // Act
        ContractOptionDTO result = contractService.addContractOption(contractId, optionDTO);

        // Assert
        assertNotNull(result);
        assertEquals(optionDTO, result);
        verify(contractOptionRepository, times(1)).save(option);
    }

    /**
     * Test pour récupérer les options d'un contrat.
     */
    @Test
    void getContractOptions_shouldReturnOptions() {
        // Arrange
        Long contractId = 1L;
        Contract contract = new Contract();
        ContractOption option = new ContractOption();
        ContractOptionDTO optionDTO = new ContractOptionDTO();
        contract.setOptions(Collections.singleton(option));
        when(contractRepository.findById(contractId)).thenReturn(Optional.of(contract));
        when(dtoMapper.toContractOptionDTO(option)).thenReturn(optionDTO);

        // Act
        List<ContractOptionDTO> result = contractService.getContractOptions(contractId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(optionDTO, result.get(0));
    }

    /**
     * Test pour supprimer une option d'un contrat.
     */
    @Test
    void deleteContractOption_shouldDeleteOptionSuccessfully() {
        // Arrange
        Long contractId = 1L;
        Long optionId = 1L;
        ContractOption option = new ContractOption();
        Contract contract = new Contract();
        option.setContract(contract);
        contract.setId(contractId);

        when(contractOptionRepository.findById(optionId)).thenReturn(Optional.of(option));

        // Act
        contractService.deleteContractOption(contractId, optionId);

        // Assert
        verify(contractOptionRepository, times(1)).delete(option);
    }
}