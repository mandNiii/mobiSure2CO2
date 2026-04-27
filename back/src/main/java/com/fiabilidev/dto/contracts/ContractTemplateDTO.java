package com.fiabilidev.dto.contracts;

import com.fiabilidev.domain.transportations.TransportationType;
import lombok.Data;

import java.util.List;

@Data
public class ContractTemplateDTO {

    private Long id;
    private String name;
    private String description;
    private Double basePrice;
    private Double baseCo2Emissions;
    private TransportationType transportationType;
    private List<AvailableOptionDTO> availableOptions;
    private List<CoverageDTO> coverages;

}
