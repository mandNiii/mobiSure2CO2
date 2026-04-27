package com.fiabilidev.dto.carbon.in;

import lombok.Data;

@Data
public class VehicleEstimateByTypeRequest {
    String vehicleType;
    String fuelType;
    double distanceValue;
    String distanceUnit;
}
