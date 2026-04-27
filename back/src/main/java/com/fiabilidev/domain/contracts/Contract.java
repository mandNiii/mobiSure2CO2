package com.fiabilidev.domain.contracts;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.fiabilidev.domain.contracts.enums.ContractStatus;
import com.fiabilidev.domain.contracts.enums.ContractType;
import com.fiabilidev.domain.transportations.TransportationType;
import com.fiabilidev.domain.users.AppClient;

import com.fiabilidev.domain.users.InsuredPerson;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

/**
 * Represents a contract instance created from a template.
 * Contains client-specific details and selected options.
 */
@Entity
@Data
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate subscriptionDate;

    private LocalDate startDate;

    private LocalDate expirationDate;

    @Enumerated(EnumType.STRING)
    private ContractStatus status;

    @Enumerated(EnumType.STRING)
    private TransportationType transportationType;

    private LocalDateTime lastModified;

    @Column(unique = true)
    private String referenceNumber;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private ContractType type;

    private Double co2Emissions;

    private boolean carbonOffsetting;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private AppClient client;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL)
    private Set<ContractOption> options = new HashSet<>();

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Assistance> assistances = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "template_id")
    private ContractTemplate template;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<InsuredPerson> insuredPersons = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "coverage_id")
    private Coverage coverage;

}
