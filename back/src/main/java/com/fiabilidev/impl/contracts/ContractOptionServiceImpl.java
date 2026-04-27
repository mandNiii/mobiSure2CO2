package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.ContractOption;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.ContractOptionRepository;
import com.fiabilidev.service.contracts.ContractOptionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of ContractOptionService.
 */
@Service
public class ContractOptionServiceImpl implements ContractOptionService {

    private static final String CONTRACT_OPTION_NOT_FOUND = "Contract option not found with ID: ";

    private final ContractOptionRepository contractOptionRepository;
    private final DtoMapper dtoMapper;

    public ContractOptionServiceImpl(ContractOptionRepository contractOptionRepository, DtoMapper dtoMapper) {
        this.contractOptionRepository = contractOptionRepository;
        this.dtoMapper = dtoMapper;
    }

    @Override
    @Transactional
    public ContractOptionDTO createContractOption(ContractOptionDTO contractOptionDTO) {
        ContractOption contractOption = dtoMapper.toContractOption(contractOptionDTO);
        ContractOption savedOption = contractOptionRepository.save(contractOption);
        return dtoMapper.toContractOptionDTO(savedOption);
    }

    @Override
    public ContractOptionDTO getContractOptionById(Long id) {
        ContractOption contractOption = contractOptionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(CONTRACT_OPTION_NOT_FOUND + id));
        return dtoMapper.toContractOptionDTO(contractOption);
    }

    @Override
    public List<ContractOptionDTO> getAllContractOptions() {
        return contractOptionRepository.findAll().stream()
                .map(dtoMapper::toContractOptionDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ContractOptionDTO updateContractOption(Long id, ContractOptionDTO contractOptionDTO) {
        ContractOption contractOption = contractOptionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(CONTRACT_OPTION_NOT_FOUND + id));

        // Update fields
        contractOption.setName(contractOptionDTO.getName());
        contractOption.setDescription(contractOptionDTO.getDescription());
        // Update other fields as necessary

        ContractOption updatedOption = contractOptionRepository.save(contractOption);
        return dtoMapper.toContractOptionDTO(updatedOption);
    }

    @Override
    @Transactional
    public void deleteContractOption(Long id) {
        ContractOption contractOption = contractOptionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(CONTRACT_OPTION_NOT_FOUND + id));
        contractOptionRepository.delete(contractOption);
    }
}
