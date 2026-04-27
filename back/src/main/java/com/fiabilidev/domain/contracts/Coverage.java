package com.fiabilidev.domain.contracts;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents a coverage type that can be added to a contract template.
 */
@Entity
@NoArgsConstructor
@Getter
@Setter
public class Coverage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String label;

    private Double price;

    @ManyToOne
    @JoinColumn(name = "template_id")
    private ContractTemplate contractTemplate;

    public Coverage(String name, String label, Double price, ContractTemplate contractTemplate) {
        this.name = name;
        this.label = label;
        this.price = price;
        this.contractTemplate = contractTemplate;
    }

}
