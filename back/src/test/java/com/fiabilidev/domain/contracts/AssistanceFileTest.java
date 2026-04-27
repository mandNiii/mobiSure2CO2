package com.fiabilidev.domain.contracts;

import com.fiabilidev.domain.users.AppInternalUser;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AssistanceFileTest {

    /**
     * Test pour vérifier que le constructeur initialise correctement les champs.
     */
    @Test
    void constructor_shouldInitializeFieldsCorrectly() {
        // Arrange
        Assistance assistance = new Assistance();
        AppInternalUser employee = new AppInternalUser();
        String description = "Test description";
        Double financialTracking = 1000.0;

        // Act
        AssistanceFile assistanceFile = new AssistanceFile(assistance, employee, description, financialTracking);

        // Assert
        assertThat(assistanceFile.getOpeningDate()).isEqualTo(LocalDate.now());
        assertThat(assistanceFile.getAssistance()).isEqualTo(assistance);
        assertThat(assistanceFile.getEmployee()).isEqualTo(employee);
        assertThat(assistanceFile.getDescription()).isEqualTo(description);
        assertThat(assistanceFile.getFinancialTracking()).isEqualTo(financialTracking);
        assertThat(assistanceFile.getComments()).isEmpty();
    }

    /**
     * Test pour vérifier que la méthode addComment ajoute un commentaire à la liste.
     */
    @Test
    void addComment_shouldAddCommentToList() {
        // Arrange
        AssistanceFile assistanceFile = new AssistanceFile();
        String comment = "This is a test comment";

        // Act
        assistanceFile.addComment(comment);

        // Assert
        assertThat(assistanceFile.getComments()).containsExactly(comment);
    }

    /**
     * Test pour vérifier que la méthode closeFile définit correctement la date de fermeture.
     */
    @Test
    void closeFile_shouldSetClosingDate() {
        // Arrange
        AssistanceFile assistanceFile = new AssistanceFile();

        // Act
        assistanceFile.closeFile();

        // Assert
        assertThat(assistanceFile.getClosingDate()).isEqualTo(LocalDate.now());
    }

    /**
     * Test pour vérifier les getters et setters.
     */
    @Test
    void gettersAndSetters_shouldSetAndGetValuesCorrectly() {
        // Arrange
        AssistanceFile assistanceFile = new AssistanceFile();
        Long id = 1L;
        LocalDate openingDate = LocalDate.now();
        LocalDate closingDate = LocalDate.now().plusDays(1);
        String description = "Test description";
        Double financialTracking = 500.0;
        Assistance assistance = new Assistance();
        AppInternalUser employee = new AppInternalUser();
        List<String> comments = List.of("Comment 1", "Comment 2");

        // Act
        assistanceFile.setId(id);
        assistanceFile.setOpeningDate(openingDate);
        assistanceFile.setClosingDate(closingDate);
        assistanceFile.setDescription(description);
        assistanceFile.setFinancialTracking(financialTracking);
        assistanceFile.setAssistance(assistance);
        assistanceFile.setEmployee(employee);
        assistanceFile.setComments(comments);

        // Assert
        assertThat(assistanceFile.getId()).isEqualTo(id);
        assertThat(assistanceFile.getOpeningDate()).isEqualTo(openingDate);
        assertThat(assistanceFile.getClosingDate()).isEqualTo(closingDate);
        assertThat(assistanceFile.getDescription()).isEqualTo(description);
        assertThat(assistanceFile.getFinancialTracking()).isEqualTo(financialTracking);
        assertThat(assistanceFile.getAssistance()).isEqualTo(assistance);
        assertThat(assistanceFile.getEmployee()).isEqualTo(employee);
        assertThat(assistanceFile.getComments()).isEqualTo(comments);
    }

    /**
     * Test pour vérifier que la liste des commentaires est initialisée vide par défaut.
     */
    @Test
    void defaultConstructor_shouldInitializeEmptyCommentsList() {
        // Act
        AssistanceFile assistanceFile = new AssistanceFile();

        // Assert
        assertThat(assistanceFile.getComments()).isEmpty();
    }
}