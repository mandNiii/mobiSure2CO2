package com.fiabilidev.service.contracts;

import com.fiabilidev.dto.contracts.ContractTemplateDTO;

import java.util.List;

/**
 * Service interface for managing contract templates.
 */
public interface ContractTemplateService {

    /**
     * Creates a new contract template.
     *
     * @param contractTemplateDTO the contract template data transfer object
     * @return the created ContractTemplateDTO
     */
    ContractTemplateDTO createContractTemplate(ContractTemplateDTO contractTemplateDTO);

    /**
     * Retrieves a contract template by its ID.
     *
     * @param id the ID of the contract template
     * @return the ContractTemplateDTO
     */
    ContractTemplateDTO getContractTemplateById(Long id);

    /**
     * Retrieves all contract templates.
     *
     * @return a list of ContractTemplateDTO
     */
    List<ContractTemplateDTO> getAllContractTemplates();

    /**
     * Updates an existing contract template.
     *
     * @param id                     the ID of the contract template
     * @param contractTemplateDTO    the updated contract template data transfer object
     * @return the updated ContractTemplateDTO
     */
    ContractTemplateDTO updateContractTemplate(Long id, ContractTemplateDTO contractTemplateDTO);

    /**
     * Deletes a contract template by its ID.
     *
     * @param id the ID of the contract template
     */
    void deleteContractTemplate(Long id);
}
