package com.fiabilidev.dto.contracts;

import lombok.Data;

/**
 * DTO representing an available option that can be added to a contract template
 */
@Data
public class AvailableOptionDTO {

    private Long id;
    private String name;
    private String description;
    private Double basePrice;
    private Double additionalCo2Emissions;
    private String coverageDetails;
    private Boolean isActive;
    private Long contractTemplateId;

}
