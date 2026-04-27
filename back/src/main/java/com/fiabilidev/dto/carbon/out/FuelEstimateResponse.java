package com.fiabilidev.dto.carbon.out;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class FuelEstimateResponse extends CarbonEmissionResult {
    private String type = "estimate-fuel";
    private String fuel_usage;
    private String fuel_name;
    private String fuel_unit;
    private String fuel_value;
}