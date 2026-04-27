package com.fiabilidev.domain.folders;

import com.fiabilidev.domain.contracts.Assistance;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AssistanceFolderItemTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement le type d'élément.
     */
    @Test
    void constructor_shouldInitializeItemTypeCorrectly() {
        // Act : Création d'une instance de AssistanceFolderItem
        AssistanceFolderItem assistanceFolderItem = new AssistanceFolderItem();

        // Assert : Vérification que le type d'élément est correctement défini
        assertThat(assistanceFolderItem.getItemType()).isEqualTo("ASSISTANCE");
    }

    /**
     * Test pour vérifier les getters et setters pour le champ assistance.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetAssistanceCorrectly() {
        // Arrange : Création d'une instance de Assistance et AssistanceFolderItem
        Assistance assistance = new Assistance();
        assistance.setId(1L);
        assistance.setDescription("Test Assistance");

        AssistanceFolderItem assistanceFolderItem = new AssistanceFolderItem();

        // Act : Définition de l'assistance
        assistanceFolderItem.setAssistance(assistance);

        // Assert : Vérification que l'assistance est correctement définie et récupérée
        assertThat(assistanceFolderItem.getAssistance()).isEqualTo(assistance);
        assertThat(assistanceFolderItem.getAssistance().getDescription()).isEqualTo("Test Assistance");
    }

    /**
     * Test pour vérifier l'héritage de la classe FolderItem.
     */
    @Test
    void shouldInheritFromFolderItem() {
        // Act : Création d'une instance de AssistanceFolderItem
        AssistanceFolderItem assistanceFolderItem = new AssistanceFolderItem();

        // Assert : Vérification que AssistanceFolderItem est une instance de FolderItem
        assertThat(assistanceFolderItem).isInstanceOf(FolderItem.class);
    }
}