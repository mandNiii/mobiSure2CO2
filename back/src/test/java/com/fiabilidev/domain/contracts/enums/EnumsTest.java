package com.fiabilidev.domain.contracts.enums;

import com.fiabilidev.domain.transportations.TransportationType;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class EnumsTest {

    /**
     * Test pour l'enum TransportationType.
     * Vérifie que toutes les valeurs de l'enum sont correctement définies
     * et que leurs descriptions et émissions de CO2 sont correctes.
     */
    @Test
    void testTransportationTypeValues() {
        // Vérifie que toutes les valeurs de l'enum sont présentes
        TransportationType[] values = TransportationType.values();
        assertNotNull(values, "TransportationType values should not be null");
        assertEquals(6, values.length, "There should be 6 transportation types");

        // Vérifie les descriptions et émissions de CO2 pour chaque type
        assertEquals("Voiture", TransportationType.CAR.getDescription());
        assertEquals(0.2, TransportationType.CAR.getCo2EmissionPerKm());

        assertEquals("Moto", TransportationType.MOTORBIKE.getDescription());
        assertEquals(0.15, TransportationType.MOTORBIKE.getCo2EmissionPerKm());

        assertEquals("Vélo", TransportationType.BIKE.getDescription());
        assertEquals(0.0, TransportationType.BIKE.getCo2EmissionPerKm());
    }

    /**
     * Test pour la méthode utilitaire getTransportationTypeFromDescription de TransportationType.
     * Vérifie que la méthode retourne le bon type de transport en fonction de la description.
     */
    @Test
    void testGetTransportationTypeFromDescription() {
        // Vérifie qu'un type valide est correctement retourné
        Optional<TransportationType> carType = TransportationType.getTransportationTypeFromDescription("Voiture");
        assertTrue(carType.isPresent(), "Car type should be found");
        assertEquals(TransportationType.CAR, carType.get(), "The type should be CAR");

        // Vérifie qu'un type invalide retourne un Optional.empty()
        Optional<TransportationType> invalidType = TransportationType.getTransportationTypeFromDescription("Invalid");
        assertFalse(invalidType.isPresent(), "Invalid type should not be found");
    }

    /**
     * Test pour l'enum ContractType.
     * Vérifie que toutes les valeurs de l'enum sont correctement définies
     * et que leurs descriptions sont correctes.
     */
    @Test
    void testContractTypeValues() {
        // Vérifie que toutes les valeurs de l'enum sont présentes
        ContractType[] values = ContractType.values();
        assertNotNull(values, "ContractType values should not be null");
        assertEquals(6, values.length, "There should be 6 contract types");

        // Vérifie les descriptions pour chaque type
        assertEquals("Contrats individuels", ContractType.INDIVIDUAL.getDescription());
        assertEquals("Contrats familiaux", ContractType.FAMILY.getDescription());
        assertEquals("Contrats professionnels", ContractType.PROFESSIONAL.getDescription());
    }

    /**
     * Test pour l'enum AssistanceType.
     * Vérifie que toutes les descriptions associées à chaque type d'assistance sont correctes.
     */
    @Test
    void testAssistanceTypeDescriptions() {
        // Vérifie que toutes les valeurs de l'enum sont présentes
        AssistanceType[] values = AssistanceType.values();
        assertNotNull(values, "AssistanceType values should not be null");
        assertEquals(7, values.length, "There should be 7 assistance types");

        // Vérifie les descriptions pour chaque type
        assertEquals("Assistance technique et diagnostique", AssistanceType.TECHNICAL_DIAGNOSTIC.getDescription());
        assertEquals("Assistance médicale", AssistanceType.MEDICAL.getDescription());
        assertEquals("Assistance de mobilité", AssistanceType.MOBILITY.getDescription());
        assertEquals("Assistance en cas de gestion de crise", AssistanceType.CRISIS_MANAGEMENT.getDescription());
        assertEquals("Assistance liée à la compensation carbone", AssistanceType.CARBON_COMPENSATION.getDescription());
        assertEquals("Support logistique", AssistanceType.LOGISTIC_SUPPORT.getDescription());
        assertEquals("Services d'urgence (eCall)", AssistanceType.EMERGENCY_CALL.getDescription());
    }
}