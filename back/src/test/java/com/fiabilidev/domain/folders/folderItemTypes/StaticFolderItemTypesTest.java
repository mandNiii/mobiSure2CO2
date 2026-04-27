package com.fiabilidev.domain.folders.folderItemTypes;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StaticFolderItemTypesTest {

    /**
     * Test pour vérifier que la constante CONTRACT est correctement définie.
     */
    @Test
    void contractConstant_shouldBeCorrectlyDefined() {
        // Assert : Vérifie que la constante CONTRACT a la valeur attendue
        assertThat(StaticFolderItemTypes.CONTRACT).isEqualTo("Contrat");
    }

    /**
     * Test pour vérifier que la constante ASSISTANCE est correctement définie.
     */
    @Test
    void assistanceConstant_shouldBeCorrectlyDefined() {
        // Assert : Vérifie que la constante ASSISTANCE a la valeur attendue
        assertThat(StaticFolderItemTypes.ASSISTANCE).isEqualTo("Demande d'assistance");
    }

    /**
     * Test pour vérifier que la constante ACCIDENT est correctement définie.
     */
    @Test
    void accidentConstant_shouldBeCorrectlyDefined() {
        // Assert : Vérifie que la constante ACCIDENT a la valeur attendue
        assertThat(StaticFolderItemTypes.ACCIDENT).isEqualTo("Sinistre");
    }

    /**
     * Test pour vérifier l'utilisation des constantes dans un scénario simulé.
     * Par exemple, vérifier qu'une méthode retourne la bonne constante.
     */
    @Test
    void constants_shouldBeUsedCorrectlyInScenarios() {
        // Simule un cas d'utilisation où les constantes sont utilisées
        String folderType = getFolderType("CONTRACT");
        assertThat(folderType).isEqualTo(StaticFolderItemTypes.CONTRACT);

        folderType = getFolderType("ASSISTANCE");
        assertThat(folderType).isEqualTo(StaticFolderItemTypes.ASSISTANCE);

        folderType = getFolderType("ACCIDENT");
        assertThat(folderType).isEqualTo(StaticFolderItemTypes.ACCIDENT);

        folderType = getFolderType("UNKNOWN");
        assertThat(folderType).isNull();
    }

    /**
     * Méthode utilitaire simulée pour tester l'utilisation des constantes.
     * @param type Le type de dossier.
     * @return La constante correspondante ou null si le type est inconnu.
     */
    private String getFolderType(String type) {
        switch (type) {
            case "CONTRACT":
                return StaticFolderItemTypes.CONTRACT;
            case "ASSISTANCE":
                return StaticFolderItemTypes.ASSISTANCE;
            case "ACCIDENT":
                return StaticFolderItemTypes.ACCIDENT;
            default:
                return null;
        }
    }
}