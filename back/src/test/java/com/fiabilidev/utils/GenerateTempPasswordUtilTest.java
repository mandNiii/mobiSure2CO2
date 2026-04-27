package com.fiabilidev.utils;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GenerateTempPasswordUtilTest {

    /**
     * Test pour vérifier que le mot de passe généré respecte les contraintes.
     */
    @Test
    void generateRandomPassword_shouldGenerateValidPassword() {
        // Act
        String password = GenerateTempPasswordUtil.generateRandomPassword();

        // Assert
        assertThat(password).hasSize(12); // Vérifie que la longueur est de 12 caractères
        assertThat(password).matches(".*[A-Z].*"); // Vérifie qu'il contient au moins une lettre majuscule
        assertThat(password).matches(".*[a-z].*"); // Vérifie qu'il contient au moins une lettre minuscule
        assertThat(password).matches(".*\\d.*"); // Vérifie qu'il contient au moins un chiffre
        assertThat(password).matches(".*[!@#$%^&*()_+\\-=\\[\\]{}|;:,.<>?].*"); // Vérifie qu'il contient au moins un caractère spécial
    }

    /**
     * Test pour vérifier que chaque mot de passe généré est unique.
     */
    @Test
    void generateRandomPassword_shouldGenerateUniquePasswords() {
        // Act
        String password1 = GenerateTempPasswordUtil.generateRandomPassword();
        String password2 = GenerateTempPasswordUtil.generateRandomPassword();

        // Assert
        assertThat(password1).isNotEqualTo(password2); // Vérifie que les mots de passe sont différents
    }
}