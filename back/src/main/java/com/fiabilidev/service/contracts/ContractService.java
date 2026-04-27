package com.fiabilidev.service.contracts;

import java.util.List;
import java.util.Optional;

import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.ContractDTO;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.dto.contracts.ContractTemplateDTO;

public interface ContractService {

    /**
     * Creates a new contract based on the provided DTO.
     *
     * @param contractDTO the contract data transfer object
     * @return the created ContractDTO
     */
    ContractDTO createContract(ContractDTO contractDTO);

    /**
     * Subscribes a client to a contract template.
     *
     * @param contractTemplateId the ID of the contract template
     * @param clientId the ID of the client
     * @return the subscribed ContractDTO
     */
    ContractDTO subscribeToContract(Long contractTemplateId, Long clientId);

    /**
     * Retrieves all contracts for a specific client.
     *
     * @param clientId the ID of the client
     * @return a list of ContractDTO
     */
    List<ContractDTO> getContractsByClient(Long clientId);

    Optional<ContractDTO> getContractByReferenceNumber(String referenceNumber);

    /**
     * Retrieves all available contract templates.
     *
     * @return a list of ContractTemplateDTO
     */
    List<ContractTemplateDTO> getAllContractTemplates();

    // Méthodes pour ContractOptions
    ContractOptionDTO addContractOption(Long contractId, ContractOptionDTO contractOptionDTO);
    List<ContractOptionDTO> getContractOptions(Long contractId);
    ContractOptionDTO updateContractOption(Long contractId, Long optionId, ContractOptionDTO contractOptionDTO);
    void deleteContractOption(Long contractId, Long optionId);

    void cancelContract(String referenceNumber);


    //methodepour les assistances 
    List<AssistanceDTO> getAssistancesByContract(Long contractId);

    String getContractStatusFromReferenceNumber(String referenceNumber);


}
