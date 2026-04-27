package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.ContractOption;
import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.domain.contracts.enums.ContractStatus;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.ContractDTO;
import com.fiabilidev.dto.contracts.ContractOptionDTO;
import com.fiabilidev.dto.contracts.ContractTemplateDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.ContractOptionRepository;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.repository.contracts.ContractRepository;
import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import com.fiabilidev.service.contracts.ContractService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final ContractTemplateRepository contractTemplateRepository;
    private final AppUserRepository appClientRepository;
    private final ContractOptionRepository contractOptionRepository;
    private final DtoMapper dtoMapper;

    public ContractServiceImpl(ContractRepository contractRepository,
                               ContractTemplateRepository contractTemplateRepository,
                               AppUserRepository appClientRepository,
                                 ContractOptionRepository contractOptionRepository,
                               DtoMapper dtoMapper) {
        this.contractRepository = contractRepository;
        this.contractTemplateRepository = contractTemplateRepository;
        this.appClientRepository = appClientRepository;
        this.contractOptionRepository = contractOptionRepository;
        this.dtoMapper = dtoMapper;
    }

    @Override
    @Transactional
    public ContractDTO createContract(ContractDTO contractDTO) {
        Contract contract = dtoMapper.toContract(contractDTO);
        Contract savedContract = contractRepository.save(contract);
        return dtoMapper.toContractDTO(savedContract);
    }

    @Override
    @Transactional
    public ContractDTO subscribeToContract(Long contractTemplateId, Long clientId) {
        ContractTemplate template = contractTemplateRepository.findById(contractTemplateId)
                .orElseThrow(() -> new IllegalArgumentException("Contract template not found"));

        AppClient client = (AppClient) appClientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found"));

        Contract contract = new Contract();
        contract.setTemplate(template);
        contract.setClient(client);
        contract.setAmount(template.getBasePrice());
        contract.setCo2Emissions(template.getBaseCo2Emissions());
        contract.setStatus(ContractStatus.ACTIVE);

        Contract savedContract = contractRepository.save(contract);
        return dtoMapper.toContractDTO(savedContract);
    }

    @Override
    public List<ContractDTO> getContractsByClient(Long clientId) {
        return contractRepository.findByClientId(clientId).stream()
                .map(dtoMapper::toContractDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ContractDTO> getContractByReferenceNumber(String referenceNumber) {
        return contractRepository.findByReferenceNumber(referenceNumber)
                .map(dtoMapper::toContractDTO);
    }

    @Override
    public List<ContractTemplateDTO> getAllContractTemplates() {
        return contractTemplateRepository.findAll().stream()
                .map(dtoMapper::toContractTemplateDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ContractOptionDTO addContractOption(Long contractId, ContractOptionDTO contractOptionDTO) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new RuntimeException("Contract not found"));

        ContractOption option = dtoMapper.toContractOption(contractOptionDTO);
        option.setContract(contract);
        ContractOption savedOption = contractOptionRepository.save(option);
        return dtoMapper.toContractOptionDTO(savedOption);
    }

    @Override
    public List<ContractOptionDTO> getContractOptions(Long contractId) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new RuntimeException("Contract not found"));

        return contract.getOptions().stream()
                .map(dtoMapper::toContractOptionDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ContractOptionDTO updateContractOption(Long contractId, Long optionId, ContractOptionDTO contractOptionDTO) {
        ContractOption option = contractOptionRepository.findById(optionId)
                .orElseThrow(() -> new RuntimeException("ContractOption not found"));

        if (!option.getContract().getId().equals(contractId)) {
            throw new RuntimeException("ContractOption does not belong to the specified Contract");
        }

        option.setName(contractOptionDTO.getName());
        option.setDescription(contractOptionDTO.getDescription());
        // Mettez à jour les autres champs nécessaires

        ContractOption updatedOption = contractOptionRepository.save(option);
        return dtoMapper.toContractOptionDTO(updatedOption);
    }

    @Override
    @Transactional
    public void deleteContractOption(Long contractId, Long optionId) {
        ContractOption option = contractOptionRepository.findById(optionId)
                .orElseThrow(() -> new RuntimeException("ContractOption not found"));

        if (!option.getContract().getId().equals(contractId)) {
            throw new RuntimeException("ContractOption does not belong to the specified Contract");
        }

        contractOptionRepository.delete(option);
    }

    @Override
    public void cancelContract(String referenceNumber) {
        Contract canceledContract = contractRepository.findByReferenceNumber(referenceNumber)
                .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        canceledContract.setStatus(ContractStatus.CANCELED);
        LocalDate now = LocalDate.now();
        canceledContract.setExpirationDate(now);
        LocalDateTime nowTime = LocalDateTime.now();
        canceledContract.setLastModified(nowTime);
        contractRepository.save(canceledContract);
    }

    @Override
    public List<AssistanceDTO> getAssistancesByContract(Long contractId) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new RuntimeException("Contract not found"));
        return contract.getAssistances().stream()
                .map(dtoMapper::toAssistanceDTO)
                .collect(Collectors.toList());
    }

    @Override
    public String getContractStatusFromReferenceNumber(String referenceNumber) {
        Contract contract = contractRepository.findByReferenceNumber(referenceNumber)
                .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        return contract.getStatus().toString();
    }
}
