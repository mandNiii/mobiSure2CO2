package com.fiabilidev.dto.carbon.in;

import lombok.Data;

@Data
public class VehicleEstimateByModelRequest {
    String vehicleMake;
    String vehicleModel;
    double distanceValue;
    String distanceUnit;
}
