package com.fiabilidev.dto.carbon.in;

import lombok.Data;

@Data
public class FlightEstimateRequest {
    String iataFrom;
    String iataTo;
    String flightClass;
    int passengers;
}
