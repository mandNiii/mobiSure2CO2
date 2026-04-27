package com.fiabilidev.dto.contracts;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class AssistanceFileDTO {
    private Long id;
    private LocalDate openingDate;
    private LocalDate closingDate;
    private String description;
    private Double financialTracking;
    private Long assistanceId;
    private Long employeeId;
    private List<String> comments;
}
