package com.fiabilidev.domain.folders;

import com.fiabilidev.domain.contracts.Contract;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ContractFolderItemTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement le type d'élément.
     */
    @Test
    void constructor_shouldInitializeItemTypeCorrectly() {
        // Act : Création d'une instance de ContractFolderItem
        ContractFolderItem contractFolderItem = new ContractFolderItem();

        // Assert : Vérification que le type d'élément est correctement défini
        assertThat(contractFolderItem.getItemType()).isEqualTo("CONTRACT");
    }


    /**
     * Test pour vérifier l'héritage de la classe FolderItem.
     */
    @Test
    void shouldInheritFromFolderItem() {
        // Act : Création d'une instance de ContractFolderItem
        ContractFolderItem contractFolderItem = new ContractFolderItem();

        // Assert : Vérification que ContractFolderItem est une instance de FolderItem
        assertThat(contractFolderItem).isInstanceOf(FolderItem.class);
    }
}