package com.fiabilidev.dto.carbon.out;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class VehicleEstimateByModelResponse extends CarbonEmissionResult {
    private String type = "estimate-vehicle";
    private String distance_unit;
    private double distance_value;
    private String vehicle_make;
    private String vehicle_model;
}
