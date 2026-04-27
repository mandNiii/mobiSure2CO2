package com.fiabilidev.dto.carbon.out;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class VehicleEstimateByTypeResponse extends CarbonEmissionResult {
    private String type = "estimate-vehicle-usage";
    private String vehicle_type;
    private String fuel_type;
    private double distance_value;
    private String distance_unit;
    private String include_wtt;
}