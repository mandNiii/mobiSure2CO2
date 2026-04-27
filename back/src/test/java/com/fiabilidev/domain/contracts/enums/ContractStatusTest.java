package com.fiabilidev.domain.contracts.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ContractStatusTest {

    /**
     * Test pour vérifier que toutes les valeurs de l'énumération sont correctement définies.
     */
    @Test
    void testEnumValues() {
        // Act : Récupération des valeurs de l'énumération
        ContractStatus[] values = ContractStatus.values();

        // Assert : Vérification que les valeurs sont correctement définies
        assertThat(values).containsExactly(ContractStatus.ACTIVE, ContractStatus.CANCELED);
    }

    /**
     * Test pour vérifier que les descriptions des valeurs de l'énumération sont correctes.
     */
    @Test
    void testEnumDescriptions() {
        // Assert : Vérification des descriptions associées à chaque valeur
        assertThat(ContractStatus.ACTIVE.getDescription()).isEqualTo("Actif");
        assertThat(ContractStatus.CANCELED.getDescription()).isEqualTo("Résilié");
    }

    /**
     * Test pour vérifier que la méthode valueOf retourne la bonne valeur de l'énumération.
     */
    @Test
    void testValueOf() {
        // Act & Assert : Vérification que valueOf retourne les bonnes valeurs
        assertThat(ContractStatus.valueOf("ACTIVE")).isEqualTo(ContractStatus.ACTIVE);
        assertThat(ContractStatus.valueOf("CANCELED")).isEqualTo(ContractStatus.CANCELED);
    }
}