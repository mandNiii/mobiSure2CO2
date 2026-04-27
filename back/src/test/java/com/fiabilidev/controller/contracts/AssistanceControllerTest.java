package com.fiabilidev.controller.contracts;

import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.AssistanceFileDTO;
import com.fiabilidev.service.contracts.AssistanceService;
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

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

class AssistanceControllerTest {

    @Mock
    private AssistanceService assistanceService;

    @InjectMocks
    private AssistanceController assistanceController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createAssistance_shouldCreateSuccessfully() {
        // Arrange
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        AssistanceDTO createdAssistanceDTO = new AssistanceDTO();
        when(assistanceService.createAssistance(assistanceDTO)).thenReturn(createdAssistanceDTO);

        // Act
        ResponseEntity<AssistanceDTO> response = assistanceController.createAssistance(assistanceDTO);

        // Assert
        assertNotNull(response);
        assertEquals(createdAssistanceDTO, response.getBody());
        verify(assistanceService, times(1)).createAssistance(assistanceDTO);
    }

    @Test
    void getAllAssistances_shouldReturnAssistances() {
        // Arrange
        List<AssistanceDTO> assistances = Collections.singletonList(new AssistanceDTO());
        when(assistanceService.getAllAssistances()).thenReturn(assistances);

        // Act
        ResponseEntity<List<AssistanceDTO>> response = assistanceController.getAllAssistances();

        // Assert
        assertNotNull(response);
        assertEquals(assistances, response.getBody());
        verify(assistanceService, times(1)).getAllAssistances();
    }

    @Test
    void getAssistanceById_shouldReturnAssistance() {
        // Arrange
        Long id = 1L;
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        when(assistanceService.getAssistanceById(id)).thenReturn(assistanceDTO);

        // Act
        ResponseEntity<AssistanceDTO> response = assistanceController.getAssistanceById(id);

        // Assert
        assertNotNull(response);
        assertEquals(assistanceDTO, response.getBody());
        verify(assistanceService, times(1)).getAssistanceById(id);
    }

    @Test
    void updateAssistance_shouldUpdateSuccessfully() {
        // Arrange
        Long id = 1L;
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        AssistanceDTO updatedAssistanceDTO = new AssistanceDTO();
        when(assistanceService.updateAssistance(id, assistanceDTO)).thenReturn(updatedAssistanceDTO);

        // Act
        ResponseEntity<AssistanceDTO> response = assistanceController.updateAssistance(id, assistanceDTO);

        // Assert
        assertNotNull(response);
        assertEquals(updatedAssistanceDTO, response.getBody());
        verify(assistanceService, times(1)).updateAssistance(id, assistanceDTO);
    }

    @Test
    void deleteAssistance_shouldDeleteSuccessfully() {
        // Arrange
        Long id = 1L;
        doNothing().when(assistanceService).deleteAssistance(id);

        // Act
        ResponseEntity<Void> response = assistanceController.deleteAssistance(id);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(assistanceService, times(1)).deleteAssistance(id);
    }

    @Test
    void assignAssistance_shouldAssignSuccessfully() {
        // Arrange
        Long assistanceId = 1L;
        Long employeeId = 2L;
        AssistanceStatus status = AssistanceStatus.IN_PROGRESS;
        AssistanceDTO updatedAssistanceDTO = new AssistanceDTO();
        when(assistanceService.assignAssistance(assistanceId, employeeId, status)).thenReturn(updatedAssistanceDTO);

        // Act
        ResponseEntity<AssistanceDTO> response = assistanceController.assignAssistance(assistanceId, employeeId, status);

        // Assert
        assertNotNull(response);
        assertEquals(updatedAssistanceDTO, response.getBody());
        verify(assistanceService, times(1)).assignAssistance(assistanceId, employeeId, status);
    }

    @Test
    void createAssistanceFile_shouldCreateSuccessfully() {
        // Arrange
        AssistanceFileDTO assistanceFileDTO = new AssistanceFileDTO();
        AssistanceFileDTO createdAssistanceFileDTO = new AssistanceFileDTO();
        when(assistanceService.createAssistanceFile(assistanceFileDTO)).thenReturn(createdAssistanceFileDTO);

        // Act
        ResponseEntity<AssistanceFileDTO> response = assistanceController.createAssistanceFile(assistanceFileDTO);

        // Assert
        assertNotNull(response);
        assertEquals(createdAssistanceFileDTO, response.getBody());
        verify(assistanceService, times(1)).createAssistanceFile(assistanceFileDTO);
    }

    @Test
    void getAssistanceFileById_shouldReturnAssistanceFile() {
        // Arrange
        Long id = 1L;
        AssistanceFileDTO assistanceFileDTO = new AssistanceFileDTO();
        when(assistanceService.getAssistanceFileById(id)).thenReturn(assistanceFileDTO);

        // Act
        ResponseEntity<AssistanceFileDTO> response = assistanceController.getAssistanceFileById(id);

        // Assert
        assertNotNull(response);
        assertEquals(assistanceFileDTO, response.getBody());
        verify(assistanceService, times(1)).getAssistanceFileById(id);
    }

    @Test
    void closeAssistanceFile_shouldCloseSuccessfully() {
        // Arrange
        Long id = 1L;
        doNothing().when(assistanceService).closeAssistanceFile(id);

        // Act
        ResponseEntity<Void> response = assistanceController.closeAssistanceFile(id);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(assistanceService, times(1)).closeAssistanceFile(id);
    }

    @Test
    void addCommentToAssistanceFile_shouldAddCommentSuccessfully() {
        // Arrange
        Long id = 1L;
        String comment = "New comment";
        AssistanceFileDTO updatedAssistanceFileDTO = new AssistanceFileDTO();
        when(assistanceService.addCommentToAssistanceFile(id, comment)).thenReturn(updatedAssistanceFileDTO);

        // Act
        ResponseEntity<AssistanceFileDTO> response = assistanceController.addCommentToAssistanceFile(id, comment);

        // Assert
        assertNotNull(response);
        assertEquals(updatedAssistanceFileDTO, response.getBody());
        verify(assistanceService, times(1)).addCommentToAssistanceFile(id, comment);
    }

}
