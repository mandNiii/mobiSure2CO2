package com.fiabilidev.dto.contracts;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.assertThat;

public class AssistanceFileDTOTest {

    @Test
    void testAssistanceFileDTO() {
        AssistanceFileDTO assistanceFileDTO = new AssistanceFileDTO();

        // Verify that the object is not null
        assertThat(assistanceFileDTO).isNotNull();
    }

    @Test
    void testGettersAndSetters() {
        AssistanceFileDTO assistanceFileDTO = new AssistanceFileDTO();
        Long id = 1L;
        LocalDate openingDate = LocalDate.now();
        LocalDate closingDate = LocalDate.now().plusDays(1);
        String description = "Test description";
        Double financialTracking = 1000.0;
        Long assistanceId = 2L;
        Long employeeId = 3L;

        assistanceFileDTO.setId(id);
        assistanceFileDTO.setOpeningDate(openingDate);
        assistanceFileDTO.setClosingDate(closingDate);
        assistanceFileDTO.setDescription(description);
        assistanceFileDTO.setFinancialTracking(financialTracking);
        assistanceFileDTO.setAssistanceId(assistanceId);
        assistanceFileDTO.setEmployeeId(employeeId);

        // Verify that the values are correctly set
        assertThat(assistanceFileDTO.getId()).isEqualTo(id);
        assertThat(assistanceFileDTO.getOpeningDate()).isEqualTo(openingDate);
        assertThat(assistanceFileDTO.getClosingDate()).isEqualTo(closingDate);
        assertThat(assistanceFileDTO.getDescription()).isEqualTo(description);
        assertThat(assistanceFileDTO.getFinancialTracking()).isEqualTo(financialTracking);
        assertThat(assistanceFileDTO.getAssistanceId()).isEqualTo(assistanceId);
        assertThat(assistanceFileDTO.getEmployeeId()).isEqualTo(employeeId);
    }

    @Test
    void testDefaultValues() {
        AssistanceFileDTO assistanceFileDTO = new AssistanceFileDTO();

        // Verify that default values are null
        assertThat(assistanceFileDTO.getId()).isNull();
        assertThat(assistanceFileDTO.getOpeningDate()).isNull();
        assertThat(assistanceFileDTO.getClosingDate()).isNull();
        assertThat(assistanceFileDTO.getDescription()).isNull();
        assertThat(assistanceFileDTO.getFinancialTracking()).isNull();
        assertThat(assistanceFileDTO.getAssistanceId()).isNull();
        assertThat(assistanceFileDTO.getEmployeeId()).isNull();
    }

    @Test
    void testEqualsAndHashCode() {
        AssistanceFileDTO assistanceFileDTO1 = new AssistanceFileDTO();
        AssistanceFileDTO assistanceFileDTO2 = new AssistanceFileDTO();

        assistanceFileDTO1.setId(1L);
        assistanceFileDTO2.setId(1L);

        // Verify that two objects with the same id are equal
        assertThat(assistanceFileDTO1).isEqualTo(assistanceFileDTO2);
        assertThat(assistanceFileDTO1.hashCode()).isEqualTo(assistanceFileDTO2.hashCode());

        assistanceFileDTO2.setId(2L);

        // Verify that two objects with different ids are not equal
        assertThat(assistanceFileDTO1).isNotEqualTo(assistanceFileDTO2);
        assertThat(assistanceFileDTO1.hashCode()).isNotEqualTo(assistanceFileDTO2.hashCode());
    }
}