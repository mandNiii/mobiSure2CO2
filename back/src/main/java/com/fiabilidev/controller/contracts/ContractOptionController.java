package com.fiabilidev.controller.contracts;

import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.service.contracts.ContractOptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for managing contract options.
 */
@RestController
@RequestMapping("/api/contract-options")
public class ContractOptionController {

    private final ContractOptionService contractOptionService;

    public ContractOptionController(ContractOptionService contractOptionService) {
        this.contractOptionService = contractOptionService;
    }

    /**
     * Creates a new contract option.
     *
     * @param contractOptionDTO the contract option data transfer object
     * @return the created ContractOptionDTO
     */
    @PostMapping
    public ResponseEntity<ContractOptionDTO> createContractOption(@RequestBody ContractOptionDTO contractOptionDTO) {
        ContractOptionDTO createdOption = contractOptionService.createContractOption(contractOptionDTO);
        return ResponseEntity.ok(createdOption);
    }

    /**
     * Retrieves all contract options.
     *
     * @return a list of ContractOptionDTO
     */
    @GetMapping
    public ResponseEntity<List<ContractOptionDTO>> getAllContractOptions() {
        List<ContractOptionDTO> options = contractOptionService.getAllContractOptions();
        return ResponseEntity.ok(options);
    }

    /**
     * Retrieves a specific contract option by ID.
     *
     * @param id the ID of the contract option
     * @return the ContractOptionDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<ContractOptionDTO> getContractOptionById(@PathVariable Long id) {
        ContractOptionDTO option = contractOptionService.getContractOptionById(id);
        return ResponseEntity.ok(option);
    }

    /**
     * Updates an existing contract option.
     *
     * @param id                the ID of the contract option
     * @param contractOptionDTO the updated contract option data transfer object
     * @return the updated ContractOptionDTO
     */
    @PutMapping("/{id}")
    public ResponseEntity<ContractOptionDTO> updateContractOption(@PathVariable Long id,
                                                                  @RequestBody ContractOptionDTO contractOptionDTO) {
        ContractOptionDTO updatedOption = contractOptionService.updateContractOption(id, contractOptionDTO);
        return ResponseEntity.ok(updatedOption);
    }

    /**
     * Deletes a contract option by ID.
     *
     * @param id the ID of the contract option
     * @return a response with no content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContractOption(@PathVariable Long id) {
        contractOptionService.deleteContractOption(id);
        return ResponseEntity.noContent().build();
    }
}
