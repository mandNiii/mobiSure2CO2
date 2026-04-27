package com.fiabilidev.domain.contracts.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ContractOptionStatusTest {

    /**
     * Test pour vérifier que toutes les valeurs de l'enum sont correctement définies.
     */
    @Test
    void testEnumValues() {
        // Act
        ContractOptionStatus[] values = ContractOptionStatus.values();

        // Assert
        assertThat(values).containsExactly(ContractOptionStatus.ACTIVE, ContractOptionStatus.CANCELLED);
    }

    /**
     * Test pour vérifier que les descriptions des valeurs de l'enum sont correctes.
     */
    @Test
    void testEnumDescriptions() {
        // Assert
        assertThat(ContractOptionStatus.ACTIVE.getDescription()).isEqualTo("Option active");
        assertThat(ContractOptionStatus.CANCELLED.getDescription()).isEqualTo("Option annulée");
    }

    /**
     * Test pour vérifier que la méthode valueOf retourne la bonne valeur de l'enum.
     */
    @Test
    void testValueOf() {
        // Act & Assert
        assertThat(ContractOptionStatus.valueOf("ACTIVE")).isEqualTo(ContractOptionStatus.ACTIVE);
        assertThat(ContractOptionStatus.valueOf("CANCELLED")).isEqualTo(ContractOptionStatus.CANCELLED);
    }
}