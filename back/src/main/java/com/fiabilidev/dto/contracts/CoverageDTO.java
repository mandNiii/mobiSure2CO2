package com.fiabilidev.dto.contracts;

import lombok.Data;

@Data
public class CoverageDTO {

    private String name;
    private String label;
    private Double price;
    private Long templateId;

}
