package com.fiabilidev.domain.transportations;

import lombok.Getter;

import java.util.Optional;

/**
 * Represents the different types of transportation available
 */
@Getter
public enum TransportationType {

    CAR("Voiture", 0.2),
    MOTORBIKE("Moto", 0.15),
    BIKE("Vélo", 0.0),
    SCOOTER("Trottinette", 0.0),
    TRAIN("Train", 0.03),
    PLANE("Avion", 0.285);

    private final String description;
    private final double co2EmissionPerKm; // kg CO2 per kilometer

    TransportationType(String description, double co2EmissionPerKm) {
        this.description = description;
        this.co2EmissionPerKm = co2EmissionPerKm;
    }

    public static Optional<TransportationType> getTransportationTypeFromDescription(String description) {
        for (TransportationType transportationType : TransportationType.values()) {
            if (transportationType.getDescription().equalsIgnoreCase(description)) {
                return Optional.of(transportationType);
            }
        }
        return Optional.empty();
    }

}
