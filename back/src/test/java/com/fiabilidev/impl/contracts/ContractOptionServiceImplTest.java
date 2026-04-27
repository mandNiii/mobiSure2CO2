package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.ContractOption;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.ContractOptionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ContractOptionServiceImplTest {

    @Mock
    private ContractOptionRepository contractOptionRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private ContractOptionServiceImpl contractOptionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test de la méthode getAllContractOptions().
     * Vérifie que toutes les options de contrat sont correctement retournées.
     */
    @Test
    void getAllContractOptions_shouldReturnAllContractOptions() {
        // Arrange
        ContractOption contractOption = new ContractOption();
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        when(contractOptionRepository.findAll()).thenReturn(List.of(contractOption));
        when(dtoMapper.toContractOptionDTO(contractOption)).thenReturn(contractOptionDTO);

        // Act
        List<ContractOptionDTO> result = contractOptionService.getAllContractOptions();

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(1, result.size(), "The result should contain 1 contract option");
        assertEquals(contractOptionDTO, result.get(0), "The contract option should match");

        verify(contractOptionRepository, times(1)).findAll();
        verify(dtoMapper, times(1)).toContractOptionDTO(contractOption);
    }

    /**
     * Test de la méthode getContractOptionById(Long id).
     * Vérifie que l'option de contrat est correctement retournée pour un ID valide.
     */
    @Test
    void getContractOptionById_shouldReturnContractOptionForValidId() {
        // Arrange
        Long validId = 1L;
        ContractOption contractOption = new ContractOption();
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        when(contractOptionRepository.findById(validId)).thenReturn(Optional.of(contractOption));
        when(dtoMapper.toContractOptionDTO(contractOption)).thenReturn(contractOptionDTO);

        // Act
        ContractOptionDTO result = contractOptionService.getContractOptionById(validId);

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(contractOptionDTO, result, "The contract option should match");

        verify(contractOptionRepository, times(1)).findById(validId);
        verify(dtoMapper, times(1)).toContractOptionDTO(contractOption);
    }

    /**
     * Test de la méthode deleteContractOption(Long id).
     * Vérifie que l'option de contrat est correctement supprimée.
     */
    @Test
    void deleteContractOption_shouldDeleteContractOptionSuccessfully() {
        // Arrange
        Long id = 1L;
        ContractOption contractOption = new ContractOption();
        when(contractOptionRepository.findById(id)).thenReturn(Optional.of(contractOption));
        doNothing().when(contractOptionRepository).delete(contractOption);

        // Act
        contractOptionService.deleteContractOption(id);

        // Assert
        verify(contractOptionRepository, times(1)).findById(id);
        verify(contractOptionRepository, times(1)).delete(contractOption);
    }
}