package com.fiabilidev.domain.contracts;

import com.fiabilidev.domain.contracts.enums.ContractOptionStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Represents an option selected by the client for their specific contract.
 * Contains the actual pricing and terms for this specific instance.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class ContractOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double basePrice;
    private Double additionalCo2Emissions;
    private LocalDateTime activationDate;
    private ContractOptionStatus status;

    @ManyToOne
    @JoinColumn(name = "contract_id")
    private Contract contract;
}
