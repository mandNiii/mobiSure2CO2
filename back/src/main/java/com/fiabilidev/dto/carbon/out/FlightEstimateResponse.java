package com.fiabilidev.dto.carbon.out;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class FlightEstimateResponse extends CarbonEmissionResult {
    private String type = "estimate-travel-flight";
    private String iata_airport_from;
    private String airport_from;
    private String iata_airport_to;
    private String airport_to;
    private String flight_class;
    private String round_trip;
    private String add_rf;
    private String include_wtt;
    private String number_of_passengers;
}