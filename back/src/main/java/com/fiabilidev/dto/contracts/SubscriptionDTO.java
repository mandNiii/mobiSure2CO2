package com.fiabilidev.dto.contracts;

import com.fiabilidev.dto.users.InsuredPersonDTO;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * Subscription request dto
 */
@Data
public class SubscriptionDTO {

    private Long contractType;
    private String transportationType;
    private String coverageType;
    private boolean carbonOffsetting;
    private Double deductible;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<Long> options;
    private List<InsuredPersonDTO> insuredPersons;
    private String vehicleBrand;
    private String vehicleModel;
    private String vehicleYear;
    private String airportDeparture;
    private String airportArrival;
    private String flightClass;
    private String yearsOfDriving;
    private Double vehicleSpecificCo2Amount;
    private String signature;
}
