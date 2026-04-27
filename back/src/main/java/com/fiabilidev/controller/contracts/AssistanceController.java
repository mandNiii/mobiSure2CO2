package com.fiabilidev.controller.contracts;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.AssistanceFileDTO;
import com.fiabilidev.service.contracts.AssistanceService;

/**
 * REST controller for managing assistances.
 */
@RestController
@RequestMapping("/api/assistances")
public class AssistanceController {

    private final AssistanceService assistanceService;

    public AssistanceController(AssistanceService assistanceService) {
        this.assistanceService = assistanceService;
    }

    /**
     * Creates a new assistance.
     *
     * @param assistanceDTO the assistance data transfer object
     * @return the created AssistanceDTO
     */
    @PostMapping
    public ResponseEntity<AssistanceDTO> createAssistance(@RequestBody AssistanceDTO assistanceDTO) {
        AssistanceDTO createdAssistance = assistanceService.createAssistance(assistanceDTO);
        return ResponseEntity.ok(createdAssistance);
    }

    /**
     * Retrieves all assistances.
     *
     * @return a list of AssistanceDTO
     */
    @GetMapping
    public ResponseEntity<List<AssistanceDTO>> getAllAssistances() {
        List<AssistanceDTO> assistances = assistanceService.getAllAssistances();
        return ResponseEntity.ok(assistances);
    }

    /**
     * Retrieves a specific assistance by ID.
     *
     * @param id the ID of the assistance
     * @return the AssistanceDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<AssistanceDTO> getAssistanceById(@PathVariable Long id) {
        AssistanceDTO assistance = assistanceService.getAssistanceById(id);
        return ResponseEntity.ok(assistance);
    }

    /**
     * Updates an existing assistance.
     *
     * @param id            the ID of the assistance
     * @param assistanceDTO the updated assistance data transfer object
     * @return the updated AssistanceDTO
     */
    @PutMapping("/{id}")
    public ResponseEntity<AssistanceDTO> updateAssistance(@PathVariable Long id,
                                                          @RequestBody AssistanceDTO assistanceDTO) {
        AssistanceDTO updatedAssistance = assistanceService.updateAssistance(id, assistanceDTO);
        return ResponseEntity.ok(updatedAssistance);
    }

    /**
     * Deletes an assistance by ID.
     *
     * @param id the ID of the assistance
     * @return a response with no content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssistance(@PathVariable Long id) {
        assistanceService.deleteAssistance(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Retrieves all pending assistances.
     *
     * @return a list of AssistanceDTO
     */
    @GetMapping("/pending")
    public ResponseEntity<List<AssistanceDTO>> getAllPendingAssistances(@RequestParam AssistanceStatus status) {
        List<AssistanceDTO> assistances = assistanceService.getAssistancesByStatus(status);
        return ResponseEntity.ok(assistances);
    }

    /**
     * Assigns an assistance to a user.
     */
    @PostMapping("/{assistanceId}/{employeeId}/status")
    public ResponseEntity<AssistanceDTO> assignAssistance(@PathVariable Long assistanceId,
                                                          @PathVariable Long employeeId,
                                                          @RequestBody AssistanceStatus status) {
        AssistanceDTO updatedAssistance = assistanceService.assignAssistance(assistanceId, employeeId, status);
        return ResponseEntity.ok(updatedAssistance);
    }


    /**
     * Creates a new assistance file for an existing assistance.
     *
     * @param assistanceFileDTO the assistance file data transfer object
     * @return the created AssistanceFileDTO
     */
    @PostMapping("/files")
    public ResponseEntity<AssistanceFileDTO> createAssistanceFile(@RequestBody AssistanceFileDTO assistanceFileDTO) {
        AssistanceFileDTO createdAssistanceFile = assistanceService.createAssistanceFile(assistanceFileDTO);
        return ResponseEntity.ok(createdAssistanceFile);
    }

    /**
     * Retrieves all assistance files.
     *
     * @return an AssistanceFileDTO
     */
    @GetMapping("/files/{id}")
    public ResponseEntity<AssistanceFileDTO> getAssistanceFileById(@PathVariable Long id) {
        AssistanceFileDTO assistanceFile = assistanceService.getAssistanceFileById(id);
        return ResponseEntity.ok(assistanceFile);
    }

    /**
     * Closes an assistance file.
     *
     * @param id the ID of the assistance file
     * @return a response with no content
     */
    @PutMapping("/files/{id}/close")
    public ResponseEntity<Void> closeAssistanceFile(@PathVariable Long id) {
        assistanceService.closeAssistanceFile(id);
        return ResponseEntity.noContent().build();
    }

    /**
 * Adds a comment to an assistance.
 *
 * @param id the ID of the assistance
 * @param comment the comment to add
 * @return the updated AssistanceDTO
 */
@PostMapping("/{id}/commentaire/{comment}")
public ResponseEntity<AssistanceFileDTO> addCommentToAssistanceFile(@PathVariable Long id, @PathVariable String comment) {
    AssistanceFileDTO updatedAssistanceFile = assistanceService.addCommentToAssistanceFile(id, comment);
    return ResponseEntity.ok(updatedAssistanceFile);
}

/**
 * Updates the financial tracking of an assistance file.
 *
 * @param id the ID of the assistance file
 * @param financialTracking the updated financial tracking
 * @return the updated AssistanceFileDTO
 */
@PutMapping("/files/{id}/financial-tracking")
public ResponseEntity<AssistanceFileDTO> updateFinancialTracking(@PathVariable Long id, @RequestBody Double financialTracking) {
    AssistanceFileDTO updatedAssistanceFile = assistanceService.updateFinancialTracking(id, financialTracking);
    return ResponseEntity.ok(updatedAssistanceFile);
}

}
