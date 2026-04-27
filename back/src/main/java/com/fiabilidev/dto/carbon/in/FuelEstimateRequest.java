package com.fiabilidev.dto.carbon.in;

import lombok.Data;

@Data
public class FuelEstimateRequest {
    String fuelUsage;
    String fuelName;
    int fuelValue;
}
