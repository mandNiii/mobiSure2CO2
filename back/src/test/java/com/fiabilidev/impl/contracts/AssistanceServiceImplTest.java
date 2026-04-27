package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.Assistance;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.impl.contracts.AssistanceServiceImpl;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.AssistanceRepository;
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

class AssistanceServiceImplTest {

    @Mock
    private AssistanceRepository assistanceRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private AssistanceServiceImpl assistanceService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test de la méthode getAllAssistances().
     * Vérifie que toutes les assistances sont correctement retournées.
     */
    @Test
    void getAllAssistances_shouldReturnAllAssistances() {
        // Arrange
        Assistance assistance = new Assistance();
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        when(assistanceRepository.findAll()).thenReturn(List.of(assistance));
        when(dtoMapper.toAssistanceDTO(assistance)).thenReturn(assistanceDTO);

        // Act
        List<AssistanceDTO> result = assistanceService.getAllAssistances();

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(1, result.size(), "The result should contain 1 assistance");
        assertEquals(assistanceDTO, result.get(0), "The assistance should match");

        verify(assistanceRepository, times(1)).findAll();
        verify(dtoMapper, times(1)).toAssistanceDTO(assistance);
    }

    /**
     * Test de la méthode getAssistanceById(Long id).
     * Vérifie que l'assistance est correctement retournée pour un ID valide.
     */
    @Test
    void getAssistanceById_shouldReturnAssistanceForValidId() {
        // Arrange
        Long validId = 1L;
        Assistance assistance = new Assistance();
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        when(assistanceRepository.findById(validId)).thenReturn(Optional.of(assistance));
        when(dtoMapper.toAssistanceDTO(assistance)).thenReturn(assistanceDTO);

        // Act
        AssistanceDTO result = assistanceService.getAssistanceById(validId);

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(assistanceDTO, result, "The assistance should match");

        verify(assistanceRepository, times(1)).findById(validId);
        verify(dtoMapper, times(1)).toAssistanceDTO(assistance);
    }

    /**
     * Test de la méthode updateAssistance(Long id, AssistanceDTO assistanceDTO).
     * Vérifie que l'assistance est correctement mise à jour.
     */
    @Test
    void updateAssistance_shouldUpdateAssistanceSuccessfully() {
        // Arrange
        Long id = 1L;
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        Assistance assistance = new Assistance();
        when(assistanceRepository.findById(id)).thenReturn(Optional.of(assistance));
        when(assistanceRepository.save(any())).thenReturn(assistance);
        when(dtoMapper.toAssistanceDTO(assistance)).thenReturn(assistanceDTO);

        // Act
        AssistanceDTO result = assistanceService.updateAssistance(id, assistanceDTO);

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(assistanceDTO, result, "The updated assistance should match");

        verify(assistanceRepository, times(1)).findById(id);
        verify(assistanceRepository, times(1)).save(assistance);
        verify(dtoMapper, times(1)).toAssistanceDTO(assistance);
    }

    /**
     * Test de la méthode deleteAssistance(Long id).
     * Vérifie que l'assistance est correctement supprimée.
     */
    @Test
    void deleteAssistance_shouldDeleteAssistanceSuccessfully() {
        // Arrange
        Long id = 1L;
        Assistance assistance = new Assistance();
        when(assistanceRepository.findById(id)).thenReturn(Optional.of(assistance));
        doNothing().when(assistanceRepository).delete(assistance);

        // Act
        assistanceService.deleteAssistance(id);

        // Assert
        verify(assistanceRepository, times(1)).findById(id);
        verify(assistanceRepository, times(1)).delete(assistance);
    }
}