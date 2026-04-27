package com.fiabilidev.domain.contracts.enums;

import lombok.Getter;

/**
 * Represents the status of a contract option
 */
@Getter
public enum ContractOptionStatus {

    ACTIVE("Option active"),
    CANCELLED("Option annulée");

    private final String description;

    ContractOptionStatus(String description) {
        this.description = description;
    }

}
