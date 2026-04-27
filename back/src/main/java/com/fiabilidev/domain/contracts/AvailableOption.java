package com.fiabilidev.domain.contracts;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents an option that can be added to a contract template.
 * These are the predefined options that clients can choose from when customizing their contract.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class AvailableOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double basePrice;

    private Double additionalCo2Emissions;

    private String coverageDetails;

    @ManyToOne
    @JoinColumn(name = "template_id")
    private ContractTemplate contractTemplate;

    public AvailableOption(String name, String description, Double basePrice, Double additionalCo2Emissions,
                           String coverageDetails, ContractTemplate contractTemplate) {
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
        this.additionalCo2Emissions = additionalCo2Emissions;
        this.coverageDetails = coverageDetails;
        this.contractTemplate = contractTemplate;
    }

}
