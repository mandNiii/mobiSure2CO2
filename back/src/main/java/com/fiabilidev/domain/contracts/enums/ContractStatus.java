package com.fiabilidev.domain.contracts.enums;

import lombok.Getter;

/**
 * Represents the different states a contract can be in
 */
@Getter
public enum ContractStatus {
    ACTIVE("Actif"),
    CANCELED("Résilié");

    private final String description;

    ContractStatus(String description) {
        this.description = description;
    }

}
