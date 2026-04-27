package com.fiabilidev.domain.contracts;

import com.fiabilidev.domain.transportations.TransportationType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a contract template that defines base parameters for contracts.
 * Templates are used to create actual contracts with predefined settings and available options.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class ContractTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double basePrice;

    private Double baseCo2Emissions;

    @Enumerated(EnumType.STRING)
    private TransportationType transportationType;

    private Double defaultDeductible;

    private Boolean isActive;

    public ContractTemplate(String name, String description, Double basePrice, Double baseCo2Emissions,
                            TransportationType transportationType, Double defaultDeductible, Boolean isActive) {
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
        this.baseCo2Emissions = baseCo2Emissions;
        this.transportationType = transportationType;
        this.defaultDeductible = defaultDeductible;
        this.isActive = isActive;
    }

    @OneToMany(mappedBy = "contractTemplate", cascade = CascadeType.ALL)
    private Set<AvailableOption> availableOptions = new HashSet<>();

    @OneToMany(mappedBy = "contractTemplate", cascade = CascadeType.ALL)
    private Set<Coverage> coverages = new HashSet<>();

}
