package com.fiabilidev.controller.contracts;

import com.fiabilidev.dto.contracts.ContractDTO;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.service.contracts.ContractService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doNothing;

class ContractControllerTest {

    @Mock
    private ContractService contractService;

    @InjectMocks
    private ContractController contractController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createContract_shouldCreateSuccessfully() {
        // Arrange
        ContractDTO contractDTO = new ContractDTO();
        ContractDTO createdContractDTO = new ContractDTO();
        when(contractService.createContract(contractDTO)).thenReturn(createdContractDTO);

        // Act
        ResponseEntity<ContractDTO> response = contractController.createContract(contractDTO);

        // Assert
        assertNotNull(response);
        assertEquals(createdContractDTO, response.getBody());
        verify(contractService, times(1)).createContract(contractDTO);
    }

    @Test
    void subscribeToContract_shouldSubscribeSuccessfully() {
        // Arrange
        Long contractTemplateId = 1L;
        Long clientId = 1L;
        ContractDTO subscribedContractDTO = new ContractDTO();
        when(contractService.subscribeToContract(contractTemplateId, clientId)).thenReturn(subscribedContractDTO);

        // Act
        ResponseEntity<ContractDTO> response = contractController.subscribeToContract(contractTemplateId, clientId);

        // Assert
        assertNotNull(response);
        assertEquals(subscribedContractDTO, response.getBody());
        verify(contractService, times(1)).subscribeToContract(contractTemplateId, clientId);
    }

    @Test
    void getContractsByClient_shouldReturnContracts() {
        // Arrange
        Long clientId = 1L;
        List<ContractDTO> contracts = Collections.singletonList(new ContractDTO());
        when(contractService.getContractsByClient(clientId)).thenReturn(contracts);

        // Act
        ResponseEntity<List<ContractDTO>> response = contractController.getContractsByClient(clientId);

        // Assert
        assertNotNull(response);
        assertEquals(contracts, response.getBody());
        verify(contractService, times(1)).getContractsByClient(clientId);
    }

    @Test
    void addContractOption_shouldAddOptionSuccessfully() {
        // Arrange
        Long contractId = 1L;
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        ContractOptionDTO createdOptionDTO = new ContractOptionDTO();
        when(contractService.addContractOption(contractId, contractOptionDTO)).thenReturn(createdOptionDTO);

        // Act
        ResponseEntity<ContractOptionDTO> response = contractController.addContractOption(contractId, contractOptionDTO);

        // Assert
        assertNotNull(response);
        assertEquals(createdOptionDTO, response.getBody());
        verify(contractService, times(1)).addContractOption(contractId, contractOptionDTO);
    }

    @Test
    void getContractOptions_shouldReturnOptions() {
        // Arrange
        Long contractId = 1L;
        List<ContractOptionDTO> options = Collections.singletonList(new ContractOptionDTO());
        when(contractService.getContractOptions(contractId)).thenReturn(options);

        // Act
        ResponseEntity<List<ContractOptionDTO>> response = contractController.getContractOptions(contractId);

        // Assert
        assertNotNull(response);
        assertEquals(options, response.getBody());
        verify(contractService, times(1)).getContractOptions(contractId);
    }

    @Test
    void updateContractOption_shouldUpdateOptionSuccessfully() {
        // Arrange
        Long contractId = 1L;
        Long optionId = 1L;
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        ContractOptionDTO updatedOptionDTO = new ContractOptionDTO();
        when(contractService.updateContractOption(contractId, optionId, contractOptionDTO)).thenReturn(updatedOptionDTO);

        // Act
        ResponseEntity<ContractOptionDTO> response = contractController.updateContractOption(contractId, optionId, contractOptionDTO);

        // Assert
        assertNotNull(response);
        assertEquals(updatedOptionDTO, response.getBody());
        verify(contractService, times(1)).updateContractOption(contractId, optionId, contractOptionDTO);
    }

    @Test
    void deleteContractOption_shouldDeleteSuccessfully() {
        // Arrange
        Long contractId = 1L;
        Long optionId = 1L;
        doNothing().when(contractService).deleteContractOption(contractId, optionId);

        // Act
        ResponseEntity<Void> response = contractController.deleteContractOption(contractId, optionId);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(contractService, times(1)).deleteContractOption(contractId, optionId);
    }
}