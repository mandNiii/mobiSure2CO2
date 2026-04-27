package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ContractTemplateServiceImplTest {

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

    /**
     * Test pour vérifier la création d'un template de contrat.
     */
    @Test
    void createContractTemplate_shouldCreateSuccessfully() {
        // Arrange
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        ContractTemplate contractTemplate = new ContractTemplate();
        when(dtoMapper.toContractTemplate(contractTemplateDTO)).thenReturn(contractTemplate);
        when(contractTemplateRepository.save(contractTemplate)).thenReturn(contractTemplate);
        when(dtoMapper.toContractTemplateDTO(contractTemplate)).thenReturn(contractTemplateDTO);

        // Act
        ContractTemplateDTO result = contractTemplateService.createContractTemplate(contractTemplateDTO);

        // Assert
        assertNotNull(result);
        assertThat(result).isEqualTo(contractTemplateDTO);
        verify(contractTemplateRepository, times(1)).save(contractTemplate);
    }

    /**
     * Test pour vérifier la récupération d'un template de contrat par ID.
     */
    @Test
    void getContractTemplateById_shouldReturnTemplate() {
        // Arrange
        Long id = 1L;
        ContractTemplate contractTemplate = new ContractTemplate();
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.of(contractTemplate));
        when(dtoMapper.toContractTemplateDTO(contractTemplate)).thenReturn(contractTemplateDTO);

        // Act
        ContractTemplateDTO result = contractTemplateService.getContractTemplateById(id);

        // Assert
        assertNotNull(result);
        assertThat(result).isEqualTo(contractTemplateDTO);
        verify(contractTemplateRepository, times(1)).findById(id);
    }

    /**
     * Test pour vérifier qu'une exception est levée si le template de contrat n'est pas trouvé.
     */
    @Test
    void getContractTemplateById_shouldThrowExceptionWhenNotFound() {
        // Arrange
        Long id = 1L;
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> contractTemplateService.getContractTemplateById(id));
        verify(contractTemplateRepository, times(1)).findById(id);
    }

    /**
     * Test pour vérifier la récupération de tous les templates de contrat.
     */
    @Test
    void getAllContractTemplates_shouldReturnTemplates() {
        // Arrange
        ContractTemplate contractTemplate = new ContractTemplate();
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        when(contractTemplateRepository.findAll()).thenReturn(Collections.singletonList(contractTemplate));
        when(dtoMapper.toContractTemplateDTO(contractTemplate)).thenReturn(contractTemplateDTO);

        // Act
        List<ContractTemplateDTO> result = contractTemplateService.getAllContractTemplates();

        // Assert
        assertNotNull(result);
        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(contractTemplateDTO);
        verify(contractTemplateRepository, times(1)).findAll();
    }

    /**
     * Test pour vérifier la mise à jour d'un template de contrat.
     */
    @Test
    void updateContractTemplate_shouldUpdateSuccessfully() {
        // Arrange
        Long id = 1L;
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        ContractTemplate contractTemplate = new ContractTemplate();
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.of(contractTemplate));
        when(contractTemplateRepository.save(contractTemplate)).thenReturn(contractTemplate);
        when(dtoMapper.toContractTemplateDTO(contractTemplate)).thenReturn(contractTemplateDTO);

        // Act
        ContractTemplateDTO result = contractTemplateService.updateContractTemplate(id, contractTemplateDTO);

        // Assert
        assertNotNull(result);
        assertThat(result).isEqualTo(contractTemplateDTO);
        verify(contractTemplateRepository, times(1)).findById(id);
        verify(contractTemplateRepository, times(1)).save(contractTemplate);
    }

    /**
     * Test pour vérifier qu'une exception est levée si le template de contrat à mettre à jour n'est pas trouvé.
     */
    @Test
    void updateContractTemplate_shouldThrowExceptionWhenNotFound() {
        // Arrange
        Long id = 1L;
        ContractTemplateDTO contractTemplateDTO = new ContractTemplateDTO();
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> contractTemplateService.updateContractTemplate(id, contractTemplateDTO));
        verify(contractTemplateRepository, times(1)).findById(id);
    }

    /**
     * Test pour vérifier la suppression d'un template de contrat.
     */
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

    /**
     * Test pour vérifier qu'une exception est levée si le template de contrat à supprimer n'est pas trouvé.
     */
    @Test
    void deleteContractTemplate_shouldThrowExceptionWhenNotFound() {
        // Arrange
        Long id = 1L;
        when(contractTemplateRepository.findById(id)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> contractTemplateService.deleteContractTemplate(id));
        verify(contractTemplateRepository, times(1)).findById(id);
    }
}