package com.fiabilidev.domain.contracts.enums;

import lombok.Getter;

/**
 * Represents the different types of contracts available
 * through the MobiSureMoinsdeCO2 platform
 */
@Getter
public enum ContractType {
    INDIVIDUAL("Contrats individuels"),
    FAMILY("Contrats familiaux"),
    PROFESSIONAL("Contrats professionnels"),
    ECO_FRIENDLY("Contrats à impact environnemental réduit"),
    MULTI_TRANSPORT("Contrats multi-transports"),
    TEMPORARY("Contrats temporaires ou à courte durée");

    private final String description;

    ContractType(String description) {
        this.description = description;
    }

}
