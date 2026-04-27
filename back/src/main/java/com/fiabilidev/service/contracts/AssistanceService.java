package com.fiabilidev.service.contracts;

import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.AssistanceFileDTO;

import java.util.List;

/**
 * Service interface for managing assistances.
 */
public interface AssistanceService {

    /**
     * Creates a new assistance.
     *
     * @param assistanceDTO the assistance data transfer object
     * @return the created AssistanceDTO
     */
    AssistanceDTO createAssistance(AssistanceDTO assistanceDTO);

    /**
     * Retrieves an assistance by its ID.
     *
     * @param id the ID of the assistance
     * @return the AssistanceDTO
     */
    AssistanceDTO getAssistanceById(Long id);

    /**
     * Retrieves all assistances.
     *
     * @return a list of AssistanceDTO
     */
    List<AssistanceDTO> getAllAssistances();

    /**
     * Updates an existing assistance.
     *
     * @param id            the ID of the assistance
     * @param assistanceDTO the updated assistance data transfer object
     * @return the updated AssistanceDTO
     */
    AssistanceDTO updateAssistance(Long id, AssistanceDTO assistanceDTO);

    /**
     * Deletes an assistance by its ID.
     *
     * @param id the ID of the assistance
     */
    void deleteAssistance(Long id);

    /**
     * Creates a new assistance file for an existing assistance.
     *
     * @param assistanceFileDTO the assistance file data transfer object
     * @return the created AssistanceFileDTO
     */
    AssistanceFileDTO createAssistanceFile(AssistanceFileDTO assistanceFileDTO);

    /**
     * Retrieves an assistance file by its ID.
     *
     * @param id the ID of the assistance file
     * @return the AssistanceFileDTO
     */
    AssistanceFileDTO getAssistanceFileById(Long id);

    /**
     * Closes an assistance file.
     *
     * @param assistanceFileId the ID of the assistance file
     */
    void closeAssistanceFile(Long assistanceFileId);

    /**
     * Retrieves all assistances by status.
     *
     * @param status the status of the assistances
     * @return a list of AssistanceDTO
     */
    List<AssistanceDTO> getAssistancesByStatus(AssistanceStatus status);

    /**
     * Assigns an assistance to an employee.
     *
     * @param assistanceId the ID of the assistance
     * @param employeeId the ID of the employee
     * @return the updated AssistanceDTO
     */
    AssistanceDTO assignAssistance(Long assistanceId,
                                   Long employeeId, AssistanceStatus assistanceStatus);


    /**
     * Adds a comment to an assistance.
     *
     * @param id the ID of the assistance
     * @param comment the comment to add
     * @return the updated AssistanceDTO
     */
    AssistanceFileDTO addCommentToAssistanceFile(Long id, String comment);

    /**
     * Updates the financial tracking of an assistance file.
     *
     * @param id the ID of the assistance file
     * @param financialTracking the updated financial tracking
     * @return the updated AssistanceFileDTO
     */
    AssistanceFileDTO updateFinancialTracking(Long id, Double financialTracking);
}
