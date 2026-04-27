package com.fiabilidev.dto.carbon.in;

import lombok.Data;

@Data
public class ElectricityEstimateRequest {
    String electricityUnit;
    double electricityValue;
    String countryName;
}
