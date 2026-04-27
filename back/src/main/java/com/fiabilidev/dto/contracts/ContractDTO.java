package com.fiabilidev.dto.contracts;

import com.fiabilidev.domain.contracts.enums.ContractStatus;
import com.fiabilidev.domain.contracts.enums.ContractType;
import com.fiabilidev.domain.transportations.TransportationType;
import com.fiabilidev.dto.users.InsuredPersonDTO;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class ContractDTO {
    // we use the reference number to identify the contract instead of the id
    private String referenceNumber;
    private LocalDate subscriptionDate;
    private LocalDate startDate;
    private LocalDate expirationDate;
    private ContractStatus status;
    private TransportationType transportationType;
    private LocalDateTime lastModified;
    private Double amount;
    private ContractType type;
    private Double co2Emissions;
    private boolean carbonOffsetting;
    private Long clientId;
    private Set<ContractOptionDTO> options;
    private Set<AssistanceDTO> assistances;
    private Set<InsuredPersonDTO> insuredPersons;
    private CoverageDTO coverage;
}
