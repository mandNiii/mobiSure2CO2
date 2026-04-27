package com.fiabilidev.utils;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GenerateUniqueReferenceUtilTest {

    /**
     * Test pour vérifier que le numéro de référence généré respecte le format attendu.
     */
    @Test
    void generateUniqueReferenceNumber_shouldGenerateValidReference() {
        // Arrange
        String prefix = "TEST-";

        // Act
        String reference = GenerateUniqueReferenceUtil.generateUniqueReferenceNumber(prefix);

        // Assert
        assertThat(reference).startsWith(prefix); // Vérifie que le préfixe est correct
        assertThat(reference).matches("TEST-\\d{8}-[A-Z0-9]{6}"); // Vérifie le format : préfixe + date + UUID
    }

    /**
     * Test pour vérifier que chaque numéro de référence généré est unique.
     */
    @Test
    void generateUniqueReferenceNumber_shouldGenerateUniqueReferences() {
        // Arrange
        String prefix = "TEST-";

        // Act
        String reference1 = GenerateUniqueReferenceUtil.generateUniqueReferenceNumber(prefix);
        String reference2 = GenerateUniqueReferenceUtil.generateUniqueReferenceNumber(prefix);

        // Assert
        assertThat(reference1).isNotEqualTo(reference2); // Vérifie que les références sont différentes
    }
}