package com.fiabilidev.service.contracts;

import com.fiabilidev.dto.contracts.ContractOptionDTO;

import java.util.List;

/**
 * Service interface for managing contract options.
 */
public interface ContractOptionService {

    /**
     * Creates a new contract option.
     *
     * @param contractOptionDTO the contract option data transfer object
     * @return the created ContractOptionDTO
     */
    ContractOptionDTO createContractOption(ContractOptionDTO contractOptionDTO);

    /**
     * Retrieves a contract option by its ID.
     *
     * @param id the ID of the contract option
     * @return the ContractOptionDTO
     */
    ContractOptionDTO getContractOptionById(Long id);

    /**
     * Retrieves all contract options.
     *
     * @return a list of ContractOptionDTO
     */
    List<ContractOptionDTO> getAllContractOptions();

    /**
     * Updates an existing contract option.
     *
     * @param id                 the ID of the contract option
     * @param contractOptionDTO  the updated contract option data transfer object
     * @return the updated ContractOptionDTO
     */
    ContractOptionDTO updateContractOption(Long id, ContractOptionDTO contractOptionDTO);

    /**
     * Deletes a contract option by its ID.
     *
     * @param id the ID of the contract option
     */
    void deleteContractOption(Long id);
}
