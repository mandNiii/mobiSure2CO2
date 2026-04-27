package com.fiabilidev.controller.contracts;

import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.service.contracts.ContractOptionService;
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

class ContractOptionControllerTest {

    @Mock
    private ContractOptionService contractOptionService;

    @InjectMocks
    private ContractOptionController contractOptionController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createContractOption_shouldCreateSuccessfully() {
        // Arrange
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        ContractOptionDTO createdOptionDTO = new ContractOptionDTO();
        when(contractOptionService.createContractOption(contractOptionDTO)).thenReturn(createdOptionDTO);

        // Act
        ResponseEntity<ContractOptionDTO> response = contractOptionController.createContractOption(contractOptionDTO);

        // Assert
        assertNotNull(response);
        assertEquals(createdOptionDTO, response.getBody());
        verify(contractOptionService, times(1)).createContractOption(contractOptionDTO);
    }

    @Test
    void getAllContractOptions_shouldReturnOptions() {
        // Arrange
        List<ContractOptionDTO> options = Collections.singletonList(new ContractOptionDTO());
        when(contractOptionService.getAllContractOptions()).thenReturn(options);

        // Act
        ResponseEntity<List<ContractOptionDTO>> response = contractOptionController.getAllContractOptions();

        // Assert
        assertNotNull(response);
        assertEquals(options, response.getBody());
        verify(contractOptionService, times(1)).getAllContractOptions();
    }

    @Test
    void getContractOptionById_shouldReturnOption() {
        // Arrange
        Long id = 1L;
        ContractOptionDTO optionDTO = new ContractOptionDTO();
        when(contractOptionService.getContractOptionById(id)).thenReturn(optionDTO);

        // Act
        ResponseEntity<ContractOptionDTO> response = contractOptionController.getContractOptionById(id);

        // Assert
        assertNotNull(response);
        assertEquals(optionDTO, response.getBody());
        verify(contractOptionService, times(1)).getContractOptionById(id);
    }

    @Test
    void updateContractOption_shouldUpdateSuccessfully() {
        // Arrange
        Long id = 1L;
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        ContractOptionDTO updatedOptionDTO = new ContractOptionDTO();
        when(contractOptionService.updateContractOption(id, contractOptionDTO)).thenReturn(updatedOptionDTO);

        // Act
        ResponseEntity<ContractOptionDTO> response = contractOptionController.updateContractOption(id, contractOptionDTO);

        // Assert
        assertNotNull(response);
        assertEquals(updatedOptionDTO, response.getBody());
        verify(contractOptionService, times(1)).updateContractOption(id, contractOptionDTO);
    }

    @Test
    void deleteContractOption_shouldDeleteSuccessfully() {
        // Arrange
        Long id = 1L;
        doNothing().when(contractOptionService).deleteContractOption(id);

        // Act
        ResponseEntity<Void> response = contractOptionController.deleteContractOption(id);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(contractOptionService, times(1)).deleteContractOption(id);
    }
}
