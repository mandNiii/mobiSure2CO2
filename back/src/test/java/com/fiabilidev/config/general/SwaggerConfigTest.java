package com.fiabilidev.config.general;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SwaggerConfigTest {

    private final SwaggerConfig swaggerConfig = new SwaggerConfig();

    /**
     * Test pour vérifier que la méthode `customOpenAPI` retourne une instance valide de `OpenAPI`.
     */
    @Test
    void customOpenAPI_shouldReturnValidOpenAPIInstance() {
        // Act
        OpenAPI openAPI = swaggerConfig.customOpenAPI();

        // Assert
        assertThat(openAPI).isNotNull(); // Vérifie que l'objet OpenAPI n'est pas null
        assertThat(openAPI.getInfo()).isNotNull(); // Vérifie que l'objet Info n'est pas null
        assertThat(openAPI.getInfo().getTitle()).isEqualTo("MobisureMoinsDeCO2 API"); // Vérifie le titre
        assertThat(openAPI.getInfo().getDescription()).isEqualTo("API for MobisureMoinsDeCO2"); // Vérifie la description
        assertThat(openAPI.getInfo().getVersion()).isEqualTo("1.0.0"); // Vérifie la version
    }
}