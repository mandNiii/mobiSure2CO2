package com.fiabilidev.controller.contracts;

import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.service.contracts.ContractTemplateService;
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
 * REST controller for managing contract templates.
 */
@RestController
@RequestMapping("/api/contract-templates")
public class ContractTemplateController {

    private final ContractTemplateService contractTemplateService;

    public ContractTemplateController(ContractTemplateService contractTemplateService) {
        this.contractTemplateService = contractTemplateService;
    }

    /**
     * Creates a new contract template.
     *
     * @param contractTemplateDTO the contract template data transfer object
     * @return the created ContractTemplateDTO
     */
    @PostMapping
    public ResponseEntity<ContractTemplateDTO> createContractTemplate(
            @RequestBody ContractTemplateDTO contractTemplateDTO) {
        ContractTemplateDTO createdTemplate = contractTemplateService.createContractTemplate(contractTemplateDTO);
        return ResponseEntity.ok(createdTemplate);
    }

    /**
     * Retrieves all contract templates.
     *
     * @return a list of ContractTemplateDTO
     */
    @GetMapping
    public ResponseEntity<List<ContractTemplateDTO>> getAllContractTemplates() {
        List<ContractTemplateDTO> templates = contractTemplateService.getAllContractTemplates();
        return ResponseEntity.ok(templates);
    }

    /**
     * Retrieves a specific contract template by ID.
     *
     * @param id the ID of the contract template
     * @return the ContractTemplateDTO
     */
    @GetMapping("/{id}")
    public ResponseEntity<ContractTemplateDTO> getContractTemplateById(@PathVariable Long id) {
        ContractTemplateDTO template = contractTemplateService.getContractTemplateById(id);
        return ResponseEntity.ok(template);
    }

    /**
     * Updates an existing contract template.
     *
     * @param id                  the ID of the contract template
     * @param contractTemplateDTO the updated contract template data transfer object
     * @return the updated ContractTemplateDTO
     */
    @PutMapping("/{id}")
    public ResponseEntity<ContractTemplateDTO> updateContractTemplate(@PathVariable Long id,
                                                                      @RequestBody ContractTemplateDTO contractTemplateDTO) {
        ContractTemplateDTO updatedTemplate = contractTemplateService.updateContractTemplate(id, contractTemplateDTO);
        return ResponseEntity.ok(updatedTemplate);
    }

    /**
     * Deletes a contract template by ID.
     *
     * @param id the ID of the contract template
     * @return a response with no content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContractTemplate(@PathVariable Long id) {
        contractTemplateService.deleteContractTemplate(id);
        return ResponseEntity.noContent().build();
    }
}
