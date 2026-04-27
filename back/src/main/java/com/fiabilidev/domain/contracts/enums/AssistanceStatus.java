package com.fiabilidev.domain.contracts.enums;

import lombok.Getter;

/**
 * Represents the different states an assistance request can be in
 */
@Getter
public enum AssistanceStatus {
    PENDING("En attente"),
    IN_PROGRESS("En cours de traitement"),
    RESOLVED("Résolu"),
    CANCELLED("Annulé"),
    CLOSED("Clôturé"),
    ESCALATED("Transféré au niveau supérieur");

    private final String description;

    AssistanceStatus(String description) {
        this.description = description;
    }

}
