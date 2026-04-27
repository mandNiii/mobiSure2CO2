package com.fiabilidev.domain.contracts.enums;

import lombok.Getter;

/**
 * Represents the different types of assistance services available
 * through the MobiSureMoinsdeCO2 platform
 */
@Getter
public enum AssistanceType {

    TECHNICAL_DIAGNOSTIC("Assistance technique et diagnostique"),
    MEDICAL("Assistance médicale"),
    MOBILITY("Assistance de mobilité"),
    CRISIS_MANAGEMENT("Assistance en cas de gestion de crise"),
    CARBON_COMPENSATION("Assistance liée à la compensation carbone"),
    LOGISTIC_SUPPORT("Support logistique"),
    EMERGENCY_CALL("Services d'urgence (eCall)");

    private final String description;

    AssistanceType(String description) {
        this.description = description;
    }

}
