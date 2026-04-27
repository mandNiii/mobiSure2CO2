package com.fiabilidev.service.contracts;

import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.impl.contracts.ContractTemplateServiceImpl;
import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import com.fiabilidev.mapper.DtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doNothing;

public class ContractTemplateServiceTest {

    @Mock
    private ContractTemplateRepository contractTemplateRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private ContractTemplateServiceImpl contractTemplateService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createContractTemplate_shouldCreateSuccessfully() {
        // Arrange
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        when(dtoMapper.toContractTemplate(any())).thenReturn(new ContractTemplate());
        when(contractTemplateRepository.save(any())).thenReturn(new ContractTemplate());
        when(dtoMapper.toContractTemplateDTO(any())).thenReturn(contractTemplateDTO);

        // Act
        ContractTemplateDTO createdTemplate = contractTemplateService.createContractTemplate(contractTemplateDTO);

        // Assert
        assertNotNull(createdTemplate);
        assertEquals(contractTemplateDTO, createdTemplate);
        verify(contractTemplateRepository, times(1)).save(any());
    }

    @Test
    void getContractTemplateById_shouldReturnTemplate() {
        // Arrange
        Long id = 1L;
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.of(new ContractTemplate()));
        when(dtoMapper.toContractTemplateDTO(any())).thenReturn(contractTemplateDTO);

        // Act
        ContractTemplateDTO foundTemplate = contractTemplateService.getContractTemplateById(id);

        // Assert
        assertNotNull(foundTemplate);
        assertEquals(contractTemplateDTO, foundTemplate);
        verify(contractTemplateRepository, times(1)).findById(id);
    }

    @Test
    void getAllContractTemplates_shouldReturnTemplates() {
        // Arrange
        List<ContractTemplateDTO> templateDTOs = Collections.singletonList(new ContractTemplateDTO());
        when(contractTemplateRepository.findAll()).thenReturn(Collections.singletonList(new ContractTemplate()));
        when(dtoMapper.toContractTemplateDTO(any())).thenReturn(templateDTOs.get(0));

        // Act
        List<ContractTemplateDTO> result = contractTemplateService.getAllContractTemplates();

        // Assert
        assertNotNull(result);
        assertEquals(templateDTOs, result);
        verify(contractTemplateRepository, times(1)).findAll();
    }

    @Test
    void updateContractTemplate_shouldUpdateSuccessfully() {
        // Arrange
        Long id = 1L;
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.of(new ContractTemplate()));
        when(contractTemplateRepository.save(any())).thenReturn(new ContractTemplate());
        when(dtoMapper.toContractTemplateDTO(any())).thenReturn(contractTemplateDTO);

        // Act
        ContractTemplateDTO updatedTemplate = contractTemplateService.updateContractTemplate(id, contractTemplateDTO);

        // Assert
        assertNotNull(updatedTemplate);
        assertEquals(contractTemplateDTO, updatedTemplate);
        verify(contractTemplateRepository, times(1)).findById(id);
        verify(contractTemplateRepository, times(1)).save(any());
    }

    @Test
    void deleteContractTemplate_shouldDeleteSuccessfully() {
        // Arrange
        Long id = 1L;
        ContractTemplate contractTemplate = new ContractTemplate();
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.of(contractTemplate));
        doNothing().when(contractTemplateRepository).delete(contractTemplate);

        // Act
        contractTemplateService.deleteContractTemplate(id);

        // Assert
        verify(contractTemplateRepository, times(1)).findById(id);
        verify(contractTemplateRepository, times(1)).delete(contractTemplate);
    }
}