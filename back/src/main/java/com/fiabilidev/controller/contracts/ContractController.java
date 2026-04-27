package com.fiabilidev.controller.contracts;

import java.util.List;
import java.util.Optional;

import com.fiabilidev.impl.contracts.InMemoryTemplateInitializer;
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

import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.ContractDTO;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.service.contracts.ContractService;

/**
 * REST controller for managing contracts.
 */
@RestController
@RequestMapping("/api/contracts")
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    /**
     * Creates a new contract.
     *
     * @param contractDTO the contract data transfer object
     * @return the created ContractDTO
     */
    @PostMapping
    public ResponseEntity<ContractDTO> createContract(@RequestBody ContractDTO contractDTO) {
        ContractDTO createdContract = contractService.createContract(contractDTO);
        return ResponseEntity.ok(createdContract);
    }

    /**
     * Subscribes a client to a contract template.
     *
     * @param contractTemplateId the ID of the contract template
     * @param clientId           the ID of the client
     * @return the subscribed ContractDTO
     */
    @PostMapping("/subscribe")
    public ResponseEntity<ContractDTO> subscribeToContract(@RequestParam Long contractTemplateId,
                                                           @RequestParam Long clientId) {
        ContractDTO subscribedContract = contractService.subscribeToContract(contractTemplateId, clientId);
        return ResponseEntity.ok(subscribedContract);
    }

    /**
     * Retrieves all contracts for a specific client.
     *
     * @param clientId the ID of the client
     * @return a list of ContractDTO
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ContractDTO>> getContractsByClient(@PathVariable Long clientId) {
        List<ContractDTO> contracts = contractService.getContractsByClient(clientId);
        return ResponseEntity.ok(contracts);
    }

    // Endpoints pour ContractOptions
    @PostMapping("/{contractId}/options")
    public ResponseEntity<ContractOptionDTO> addContractOption(@PathVariable Long contractId,
                                                               @RequestBody ContractOptionDTO contractOptionDTO) {
        ContractOptionDTO createdOption = contractService.addContractOption(contractId, contractOptionDTO);
        return ResponseEntity.ok(createdOption);
    }

    @GetMapping("/{contractId}/options")
    public ResponseEntity<List<ContractOptionDTO>> getContractOptions(@PathVariable Long contractId) {
        List<ContractOptionDTO> options = contractService.getContractOptions(contractId);
        return ResponseEntity.ok(options);
    }

    @GetMapping("/contract/{referenceNumber}")
    public ResponseEntity<ContractDTO> getContractByReferenceNumber(@PathVariable String referenceNumber) {
        Optional<ContractDTO> contract = contractService.getContractByReferenceNumber(referenceNumber);
        return contract.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{contractId}/options/{optionId}")
    public ResponseEntity<ContractOptionDTO> updateContractOption(@PathVariable Long contractId,
                                                                  @PathVariable Long optionId,
                                                                  @RequestBody ContractOptionDTO contractOptionDTO) {
        ContractOptionDTO updatedOption = contractService.updateContractOption(contractId, optionId, contractOptionDTO);
        return ResponseEntity.ok(updatedOption);
    }

    @PostMapping("/{referenceNumber}/cancel")
    public void cancelContract(@PathVariable String referenceNumber) {
        contractService.cancelContract(referenceNumber);
    }

    @DeleteMapping("/{contractId}/options/{optionId}")
    public ResponseEntity<Void> deleteContractOption(@PathVariable Long contractId,
                                                     @PathVariable Long optionId) {
        contractService.deleteContractOption(contractId, optionId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Retrieves all assistances by contract.
     * @param contractId the ID of the contract
     * @return a list of AssistanceDTO
     */
    @GetMapping("/{contractId}/assistances")
    public ResponseEntity<List<AssistanceDTO>> getAssistancesByContract(@PathVariable Long contractId) {
    List<AssistanceDTO> assistances = contractService.getAssistancesByContract(contractId);
    return ResponseEntity.ok(assistances);
    }

    @GetMapping("/{referenceNumber}/contractStatus")
    public String getContractStatusFromReferenceNumber(@PathVariable String referenceNumber) {
        return contractService.getContractStatusFromReferenceNumber(referenceNumber);
    }

}
