package com.fiabilidev.dto.carbon.out;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ElectricityEstimateResponse extends CarbonEmissionResult {
    private String type = "estimate-electricity";
    private String electricity_unit;
    private String electricity_value;
    private String country_name;
}