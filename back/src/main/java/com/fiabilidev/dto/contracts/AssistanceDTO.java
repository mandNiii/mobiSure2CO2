package com.fiabilidev.dto.contracts;

import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import com.fiabilidev.domain.contracts.enums.AssistanceType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssistanceDTO {

    private Long id;
    private String assistanceReferenceNumber;
    private LocalDateTime requestDate;
    private String description;
    private AssistanceType type;
    private AssistanceStatus status;
    private String contractReferenceNumber;
    private Long AssistanceFileId;
}
