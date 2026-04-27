package com.fiabilidev.controller.carbon;

import com.fiabilidev.dto.carbon.in.ElectricityEstimateRequest;
import com.fiabilidev.dto.carbon.in.FlightEstimateRequest;
import com.fiabilidev.dto.carbon.in.FuelEstimateRequest;
import com.fiabilidev.dto.carbon.in.VehicleEstimateByModelRequest;
import com.fiabilidev.dto.carbon.in.VehicleEstimateByTypeRequest;
import com.fiabilidev.dto.carbon.out.AirportDetails;
import com.fiabilidev.dto.carbon.out.ApiResponse;
import com.fiabilidev.dto.carbon.out.CarMake;
import com.fiabilidev.dto.carbon.out.ElectricityEstimateResponse;
import com.fiabilidev.dto.carbon.out.FlightEstimateResponse;
import com.fiabilidev.dto.carbon.out.FuelEstimateResponse;
import com.fiabilidev.dto.carbon.out.VehicleEstimateByModelResponse;
import com.fiabilidev.dto.carbon.out.VehicleEstimateByTypeResponse;
import com.fiabilidev.service.carbon.CarbonSutraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


// TODO : des enums pour les types de véhicules, les types de carburants, les unités de mesure, types d'usages, etc.
//  Voir : https://rapidapi.com/carbonsutra/api/carbonsutra1
/**
 * REST controller for handling carbon emission estimates.
 */
@RestController
@RequestMapping("/api/carbon")
public class CarbonEstimateController {

    private final CarbonSutraService carbonSutraService;

    public CarbonEstimateController(CarbonSutraService carbonSutraService) {
        this.carbonSutraService = carbonSutraService;
    }

    @GetMapping("/vehicles/brands")
    public ResponseEntity<List<CarMake>> getVehicleBrands() {
        List<CarMake> brands = carbonSutraService.getLocalVehicleBrands();
        return ResponseEntity.ok(brands);
    }

    @GetMapping("/vehicles/models")
    public ResponseEntity<List<String>> getVehicleModels(@RequestParam String make) {
        List<String> models = carbonSutraService.getLocalVehicleModels(make);
        return ResponseEntity.ok(models);
    }
    @GetMapping("/airports/iata")
    public ResponseEntity<List<String>> getIataCodesForCountry(@RequestParam String country) {
        List<String> iataCodes = carbonSutraService.getIataCodesForCountry(country);
        return ResponseEntity.ok(iataCodes);
    }

    @GetMapping("/airports/details")
    public ResponseEntity<AirportDetails> getAirportDetails(@RequestParam String iata) {
        AirportDetails details = carbonSutraService.getAirportDetailsByIata(iata);
        return ResponseEntity.ok(details);
    }

    /**
     * Example response:
     * {
     *     "data": {
     *         "co2e_gm": 19721.0,
     *         "co2e_kg": 19.72,
     *         "co2e_mt": 0.02,
     *         "co2e_lb": 43.47,
     *         "type": "estimate-vehicle",
     *         "distance_unit": "km",
     *         "distance_value": 100.0,
     *         "vehicle_make": "Toyota",
     *         "vehicle_model": "Corolla"
     *     },
     *     "success": true,
     *     "status": 200
     * }
     */
    @PostMapping("/estimate/vehicle/model")
    public ResponseEntity<ApiResponse<VehicleEstimateByModelResponse>> estimateByVehicleModel
    (@RequestBody VehicleEstimateByModelRequest request) {
        ApiResponse<VehicleEstimateByModelResponse> estimate = carbonSutraService.postCarbonEstimateByModel(request);
        return ResponseEntity.ok(estimate);
    }

    /**
     * Example response:
     * {
     *     "data": {
     *         "co2e_gm": 42372.8,
     *         "co2e_kg": 42.37,
     *         "co2e_mt": 0.04,
     *         "co2e_lb": 93.41,
     *         "type": "estimate-vehicle-usage",
     *         "vehicle_type": "Car-Size-Average",
     *         "fuel_type": "Diesel",
     *         "distance_value": 200.0,
     *         "distance_unit": "km",
     *         "include_wtt": "Y"
     *     },
     *     "success": true,
     *     "status": 200
     * }
     */
    @PostMapping("/estimate/vehicle/type")
    public ResponseEntity<ApiResponse<VehicleEstimateByTypeResponse>> estimateByVehicleType
    (@RequestBody VehicleEstimateByTypeRequest request) {
        ApiResponse<VehicleEstimateByTypeResponse> estimate = carbonSutraService.postCarbonEstimateByType(request);
        return ResponseEntity.ok(estimate);
    }

    /**
     * Example response:
     * {
     *     "data": {
     *         "co2e_gm": 39956.0,
     *         "co2e_kg": 39.96,
     *         "co2e_mt": 0.04,
     *         "co2e_lb": 88.1,
     *         "type": "estimate-fuel",
     *         "fuel_usage": "commercial",
     *         "fuel_name": "Diesel",
     *         "fuel_unit": "litre",
     *         "fuel_value": "15"
     *     },
     *     "success": true,
     *     "status": 200
     * }
     */
    @PostMapping("/estimate/fuel")
    public ResponseEntity<ApiResponse<FuelEstimateResponse>> estimateFuelConsumption(
            @RequestBody FuelEstimateRequest request) {
        ApiResponse<FuelEstimateResponse> estimate = carbonSutraService.postFuelConsumptionEstimate(request);
        return ResponseEntity.ok(estimate);
    }

    /**
     * Example response:
     * {
     *     "data": {
     *         "co2e_gm": 6000.0,
     *         "co2e_kg": 6.0,
     *         "co2e_mt": 0.01,
     *         "co2e_lb": 13.23,
     *         "type": "estimate-electricity",
     *         "electricity_unit": "kWh",
     *         "electricity_value": "100.0",
     *         "country_name": "France"
     *     },
     *     "success": true,
     *     "status": 200
     * }
     */
    @PostMapping("/estimate/electricity")
    public ResponseEntity<ApiResponse<ElectricityEstimateResponse>> estimateElectricityUsage
    (@RequestBody ElectricityEstimateRequest request) {
        ApiResponse<ElectricityEstimateResponse> estimate = carbonSutraService.postElectricityUsageEstimate(request);
        return ResponseEntity.ok(estimate);
    }

    /**
     * Example response:
     * {
     *     "data": {
     *         "co2e_gm": 3528256.0,
     *         "co2e_kg": 3528.26,
     *         "co2e_mt": 3.53,
     *         "co2e_lb": 7778.4,
     *         "type": "estimate-travel-flight",
     *         "iata_airport_from": "CDG",
     *         "airport_from": "Charles de Gaulle International Airport",
     *         "iata_airport_to": "JFK",
     *         "airport_to": "John F Kennedy International Airport",
     *         "flight_class": "Economy",
     *         "round_trip": "Y",
     *         "add_rf": "Y",
     *         "include_wtt": "Y",
     *         "number_of_passengers": "2"
     *     },
     *     "success": true,
     *     "status": 200
     * }
     */
    @PostMapping("/estimate/flight")
    public ResponseEntity<ApiResponse<FlightEstimateResponse>> estimateFlightTravel(
            @RequestBody FlightEstimateRequest request) {
        ApiResponse<FlightEstimateResponse> estimate = carbonSutraService.postFlightTravelEstimate(request);
        return ResponseEntity.ok(estimate);
    }
}