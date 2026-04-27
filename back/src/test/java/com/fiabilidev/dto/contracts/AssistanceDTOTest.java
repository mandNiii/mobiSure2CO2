package com.fiabilidev.dto.contracts;

import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import com.fiabilidev.domain.contracts.enums.AssistanceType;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.assertj.core.api.Assertions.assertThat;

public class AssistanceDTOTest {

    @Test
    void testAssistanceDTO() {
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        // Verify that the object is not null
        assertThat(assistanceDTO).isNotNull();
    }

    @Test
    void testGettersAndSetters() {
        AssistanceDTO assistanceDTO = new AssistanceDTO();
        LocalDateTime now = LocalDateTime.now();
        AssistanceType type = AssistanceType.TECHNICAL_DIAGNOSTIC;
        AssistanceStatus status = AssistanceStatus.PENDING;
        String contractId = "REF";
        assistanceDTO.setRequestDate(now);
        assistanceDTO.setType(type);
        assistanceDTO.setStatus(status);

        // Verify that the values are correctly set
        assertThat(assistanceDTO.getRequestDate()).isEqualTo(now);
        assertThat(assistanceDTO.getType()).isEqualTo(type);
        assertThat(assistanceDTO.getStatus()).isEqualTo(status);
    }
}