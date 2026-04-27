package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import com.fiabilidev.service.contracts.ContractTemplateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of ContractTemplateService.
 */
@Service
public class ContractTemplateServiceImpl implements ContractTemplateService {

    private final ContractTemplateRepository contractTemplateRepository;
    private final DtoMapper dtoMapper;

    public ContractTemplateServiceImpl(ContractTemplateRepository contractTemplateRepository, DtoMapper dtoMapper) {
        this.contractTemplateRepository = contractTemplateRepository;
        this.dtoMapper = dtoMapper;
    }

    @Override
    @Transactional
    public ContractTemplateDTO createContractTemplate(ContractTemplateDTO contractTemplateDTO) {
        ContractTemplate contractTemplate = dtoMapper.toContractTemplate(contractTemplateDTO);
        ContractTemplate savedTemplate = contractTemplateRepository.save(contractTemplate);
        return dtoMapper.toContractTemplateDTO(savedTemplate);
    }

    @Override
    public ContractTemplateDTO getContractTemplateById(Long id) {
        ContractTemplate contractTemplate = contractTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract template not found with ID: " + id));
        return dtoMapper.toContractTemplateDTO(contractTemplate);
    }

    @Override
    public List<ContractTemplateDTO> getAllContractTemplates() {
        return contractTemplateRepository.findAll().stream()
                .map(dtoMapper::toContractTemplateDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ContractTemplateDTO updateContractTemplate(Long id, ContractTemplateDTO contractTemplateDTO) {
        ContractTemplate contractTemplate = contractTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract template not found with ID: " + id));

        // Update fields
        contractTemplate.setName(contractTemplateDTO.getName());
        contractTemplate.setDescription(contractTemplateDTO.getDescription());
        contractTemplate.setBasePrice(contractTemplateDTO.getBasePrice());
        contractTemplate.setBaseCo2Emissions(contractTemplateDTO.getBaseCo2Emissions());

        // TODO : Update transportation type if necessary
        /*
        if (contractTemplateDTO.getTransportationId() != null) {
            Transportation transportation = transportationRepository.findById(contractTemplateDTO.getTransportationId())
                    .orElseThrow(() -> new RuntimeException("Transportation not found with ID: " + contractTemplateDTO.getTransportationId()));
            contractTemplate.setTransportation(transportation);
        }
        */

        // Update other fields as necessary

        ContractTemplate updatedTemplate = contractTemplateRepository.save(contractTemplate);
        return dtoMapper.toContractTemplateDTO(updatedTemplate);
    }

    @Override
    @Transactional
    public void deleteContractTemplate(Long id) {
        ContractTemplate contractTemplate = contractTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract template not found with ID: " + id));
        contractTemplateRepository.delete(contractTemplate);
    }
}
