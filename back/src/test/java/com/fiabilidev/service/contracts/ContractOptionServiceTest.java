package com.fiabilidev.service.contracts;

import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.domain.contracts.ContractOption;
import com.fiabilidev.impl.contracts.ContractOptionServiceImpl;
import com.fiabilidev.repository.contracts.ContractOptionRepository;
import com.fiabilidev.mapper.DtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doNothing;

public class ContractOptionServiceTest {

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

    @Test
    void createContractOption_shouldCreateSuccessfully() {
        // Arrange
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        ContractOption contractOption = new ContractOption();
        when(dtoMapper.toContractOption(contractOptionDTO)).thenReturn(contractOption);
        when(contractOptionRepository.save(any())).thenReturn(contractOption);
        when(dtoMapper.toContractOptionDTO(contractOption)).thenReturn(contractOptionDTO);

        // Act
        ContractOptionDTO createdContractOption = contractOptionService.createContractOption(contractOptionDTO);

        // Assert
        assertNotNull(createdContractOption);
        assertEquals(contractOptionDTO, createdContractOption);
        verify(contractOptionRepository, times(1)).save(any());
    }

    @Test
    void getAllContractOptions_shouldReturnContractOptions() {
        // Arrange
        List<ContractOption> contractOptions = Collections.singletonList(new ContractOption());
        List<ContractOptionDTO> contractOptionDTOs = Collections.singletonList(new ContractOptionDTO());
        when(contractOptionRepository.findAll()).thenReturn(contractOptions);
        when(dtoMapper.toContractOptionDTO(any(ContractOption.class))).thenReturn(contractOptionDTOs.get(0));

        // Act
        List<ContractOptionDTO> result = contractOptionService.getAllContractOptions();

        // Assert
        assertNotNull(result);
        assertEquals(contractOptionDTOs, result);
        verify(contractOptionRepository, times(1)).findAll();
    }

    @Test
    void getContractOptionById_shouldReturnContractOption() {
        // Arrange
        Long id = 1L;
        ContractOption contractOption = new ContractOption();
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        when(contractOptionRepository.findById(id)).thenReturn(Optional.of(contractOption));
        when(dtoMapper.toContractOptionDTO(contractOption)).thenReturn(contractOptionDTO);

        // Act
        ContractOptionDTO result = contractOptionService.getContractOptionById(id);

        // Assert
        assertNotNull(result);
        assertEquals(contractOptionDTO, result);
        verify(contractOptionRepository, times(1)).findById(id);
    }

    @Test
    void updateContractOption_shouldUpdateSuccessfully() {
        // Arrange
        Long id = 1L;
        ContractOptionDTO contractOptionDTO = new ContractOptionDTO();
        ContractOption contractOption = new ContractOption();
        when(contractOptionRepository.findById(id)).thenReturn(Optional.of(contractOption));
        when(contractOptionRepository.save(any())).thenReturn(contractOption);
        when(dtoMapper.toContractOptionDTO(contractOption)).thenReturn(contractOptionDTO);

        // Act
        ContractOptionDTO updatedContractOption = contractOptionService.updateContractOption(id, contractOptionDTO);

        // Assert
        assertNotNull(updatedContractOption);
        assertEquals(contractOptionDTO, updatedContractOption);
        verify(contractOptionRepository, times(1)).save(any());
    }

    @Test
    void deleteContractOption_shouldDeleteSuccessfully() {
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