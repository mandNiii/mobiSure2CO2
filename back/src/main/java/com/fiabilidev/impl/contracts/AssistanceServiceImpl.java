package com.fiabilidev.impl.contracts;

import java.util.List;
import java.util.stream.Collectors;

import com.fiabilidev.repository.users.AppInternalUserRepository;
import com.fiabilidev.utils.GenerateUniqueReferenceUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fiabilidev.domain.contracts.Assistance;
import com.fiabilidev.domain.contracts.AssistanceFile;
import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.dto.contracts.AssistanceDTO;
import com.fiabilidev.dto.contracts.AssistanceFileDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.contracts.AssistanceFileRepository;
import com.fiabilidev.repository.contracts.AssistanceRepository;
import com.fiabilidev.repository.contracts.ContractRepository;
import com.fiabilidev.service.contracts.AssistanceService;
import com.fiabilidev.service.notifications.NotificationService;

/**
 * Implementation of AssistanceService.
 */
@Service
public class AssistanceServiceImpl implements AssistanceService {

    private static final String EMPLOYEE_NOT_FOUND = "Employee not found with id : ";

    private static final String ASSISTANCE_NOT_FOUND = "Assistance not found with id : ";
    private final AssistanceRepository assistanceRepository;
    private final AssistanceFileRepository assistanceFileRepository;
    private final ContractRepository contractRepository;
    private final DtoMapper dtoMapper;
    private final NotificationService notificationService;
    private final AppInternalUserRepository appInternalUserRepository;

    public AssistanceServiceImpl(AssistanceRepository assistanceRepository, DtoMapper dtoMapper,
                                 AssistanceFileRepository assistanceFileRepository,
                                 NotificationService notificationService, ContractRepository contractRepository,
                                 AppInternalUserRepository appInternalUserRepository) {
        this.assistanceRepository = assistanceRepository;
        this.dtoMapper = dtoMapper;
        this.assistanceFileRepository = assistanceFileRepository;
        this.notificationService = notificationService;
        this.contractRepository = contractRepository;
        this.appInternalUserRepository = appInternalUserRepository;
    }

    @Override
    @Transactional
    public AssistanceDTO createAssistance(AssistanceDTO assistanceDTO) {
        Contract contract = contractRepository.findByReferenceNumber(assistanceDTO.getContractReferenceNumber())
            .orElseThrow(() -> new IllegalArgumentException("Contract not found"));
        Assistance assistance = dtoMapper.toAssistance(assistanceDTO);
        assistance.setContract(contract);
        String ref;
        do {
            ref = GenerateUniqueReferenceUtil.generateUniqueReferenceNumber("ASSISTANCE-");
        } while (assistanceRepository.existsByAssistanceReferenceNumber(ref));
        assistance.setAssistanceReferenceNumber(ref);

        Assistance savedAssistance = assistanceRepository.save(assistance);
        return dtoMapper.toAssistanceDTO(savedAssistance);
    }

    @Override
    public AssistanceDTO getAssistanceById(Long id) {
        Assistance assistance = assistanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(EMPLOYEE_NOT_FOUND + id));
        return dtoMapper.toAssistanceDTO(assistance);
    }

    @Override
    public List<AssistanceDTO> getAllAssistances() {
        return assistanceRepository.findAll().stream()
                .map(dtoMapper::toAssistanceDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AssistanceDTO updateAssistance(Long id, AssistanceDTO assistanceDTO) {
        Assistance assistance = assistanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ASSISTANCE_NOT_FOUND+ id));

        assistance.setType(assistanceDTO.getType());
        assistance.setStatus(assistanceDTO.getStatus());

        Assistance updatedAssistance = assistanceRepository.save(assistance);
        return dtoMapper.toAssistanceDTO(updatedAssistance);
    }

    @Override
    @Transactional
    public void deleteAssistance(Long id) {
        Assistance assistance = assistanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ASSISTANCE_NOT_FOUND + id));
        assistanceRepository.delete(assistance);
    }

    @Override
    @Transactional
    public AssistanceFileDTO createAssistanceFile(AssistanceFileDTO assistanceFileDTO) {

        Assistance assistance = assistanceRepository.findById(assistanceFileDTO.getAssistanceId())
                .orElseThrow(() ->
                        new IllegalArgumentException(ASSISTANCE_NOT_FOUND + assistanceFileDTO.getAssistanceId()));

        AppInternalUser employee = appInternalUserRepository.findById(assistanceFileDTO.getEmployeeId())
                        .orElseThrow(() -> new IllegalArgumentException(EMPLOYEE_NOT_FOUND
                                + assistanceFileDTO.getEmployeeId()));

        assistance.setStatus(AssistanceStatus.IN_PROGRESS);
                
        AssistanceFile assistanceFile = new AssistanceFile(assistance, employee, assistanceFileDTO.getDescription(),
                assistanceFileDTO.getFinancialTracking());
    
        AssistanceFile savedAssistanceFile = assistanceFileRepository.save(assistanceFile);

        notificationService.notifyAppUser(assistance.getContract().getClient().getId(),
                String.format("Votre demande d'assistance a été prise en charge par %s %s",
                        employee.getFirstName(), employee.getLastName()));

        return dtoMapper.toAssistanceFileDTO(savedAssistanceFile);
    }

    @Override
    @Transactional
    public AssistanceFileDTO getAssistanceFileById(Long id) {
        AssistanceFile assistanceFile = assistanceFileRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ASSISTANCE_NOT_FOUND + id));
        return dtoMapper.toAssistanceFileDTO(assistanceFile);
    }

    @Override
    @Transactional
    public void closeAssistanceFile(Long assistanceFileId) {
        AssistanceFile assistanceFile = assistanceFileRepository.findById(assistanceFileId)
                .orElseThrow(() -> new IllegalArgumentException(ASSISTANCE_NOT_FOUND + assistanceFileId));
        assistanceFile.closeFile();
        assistanceRepository.findById(assistanceFile.getAssistance().getId())
                .ifPresent(assistance -> assistance.setStatus(AssistanceStatus.CLOSED));
        assistanceFileRepository.save(assistanceFile);
    }


    @Override
    public List<AssistanceDTO> getAssistancesByStatus(AssistanceStatus status) {
        return assistanceRepository.findByStatus(status).stream()
                .map(dtoMapper::toAssistanceDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AssistanceDTO assignAssistance(Long assistanceId,
                                          Long employeeId, AssistanceStatus status) {
        Assistance assistance = assistanceRepository.findById(assistanceId)
                .orElseThrow(() -> new IllegalArgumentException(ASSISTANCE_NOT_FOUND + assistanceId));
        AppInternalUser employee = appInternalUserRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException(EMPLOYEE_NOT_FOUND + employeeId));
        assistance.setStatus(status);
        assistance.setEmployee(employee);
    
        Assistance updatedAssistance = assistanceRepository.save(assistance);
        return dtoMapper.toAssistanceDTO(updatedAssistance);
    }


    @Override
    @Transactional
    public AssistanceFileDTO addCommentToAssistanceFile(Long id, String comment) {
        AssistanceFile assistanceFile = assistanceFileRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ASSISTANCE_NOT_FOUND + id));
        assistanceFile.addComment(comment);
        AssistanceFile updatedAssistance = assistanceFileRepository.save(assistanceFile);
        return dtoMapper.toAssistanceFileDTO(updatedAssistance);
    }

    @Override
    public AssistanceFileDTO updateFinancialTracking(Long id, Double financialTracking){
        AssistanceFile assistanceFile = assistanceFileRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(ASSISTANCE_NOT_FOUND + id));
        assistanceFile.setFinancialTracking(financialTracking);
        AssistanceFile updatedAssistance = assistanceFileRepository.save(assistanceFile);
        return dtoMapper.toAssistanceFileDTO(updatedAssistance);
    }
}
