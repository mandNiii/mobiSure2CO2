package com.fiabilidev.dto.contracts;

import com.fiabilidev.domain.contracts.enums.ContractOptionStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ContractOptionDTO {

    private String name;
    private String description;
    private Double basePrice;
    private Double additionalCo2Emissions;
    private LocalDateTime activationDate;
    private ContractOptionStatus status;
    private Long contractId;
}
