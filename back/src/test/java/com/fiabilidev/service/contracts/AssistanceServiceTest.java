package com.fiabilidev.service.contracts;

import com.fiabilidev.domain.contracts.Assistance;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.impl.contracts.AssistanceServiceImpl;
import com.fiabilidev.repository.contracts.AssistanceRepository;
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

class AssistanceServiceTest {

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



    @Test
    void getAllAssistances_shouldReturnAssistances() {
        // Arrange
        List<Assistance> assistances = Collections.singletonList(new Assistance());
        List<AssistanceDTO> assistanceDTOs = Collections.singletonList(new AssistanceDTO());
        when(assistanceRepository.findAll()).thenReturn(assistances);
        when(dtoMapper.toAssistanceDTO(any(Assistance.class))).thenReturn(assistanceDTOs.getFirst());

        // Act
        List<AssistanceDTO> result = assistanceService.getAllAssistances();

        // Assert
        assertNotNull(result);
        assertEquals(assistanceDTOs, result);
        verify(assistanceRepository, times(1)).findAll();
    }

    @Test
    void getAssistanceById_shouldReturnAssistance() {
        // Arrange
        Long id = 1L;
        Assistance assistance = new Assistance();
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        when(assistanceRepository.findById(id)).thenReturn(Optional.of(assistance));
        when(dtoMapper.toAssistanceDTO(assistance)).thenReturn(assistanceDTO);

        // Act
        AssistanceDTO result = assistanceService.getAssistanceById(id);

        // Assert
        assertNotNull(result);
        assertEquals(assistanceDTO, result);
        verify(assistanceRepository, times(1)).findById(id);
    }

    @Test
    void updateAssistance_shouldUpdateSuccessfully() {
        // Arrange
        Long id = 1L;
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        Assistance assistance = new Assistance();
        when(assistanceRepository.findById(id)).thenReturn(Optional.of(assistance));
        when(assistanceRepository.save(any())).thenReturn(assistance);
        when(dtoMapper.toAssistanceDTO(assistance)).thenReturn(assistanceDTO);

        // Act
        AssistanceDTO updatedAssistance = assistanceService.updateAssistance(id, assistanceDTO);

        // Assert
        assertNotNull(updatedAssistance);
        assertEquals(assistanceDTO, updatedAssistance);
        verify(assistanceRepository, times(1)).save(any());
    }

    @Test
    void deleteAssistance_shouldDeleteSuccessfully() {
        // Arrange
        Long id = 1L;
        Assistance assistance = new Assistance();
        when(assistanceRepository.findById(id)).thenReturn(Optional.of(assistance));
        doNothing().when(assistanceRepository).delete(assistance);

        // Act
        assistanceService.deleteAssistance(id);

        // Assert
        verify(assistanceRepository, times(1)).delete(assistance);
    }
}