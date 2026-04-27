package com.fiabilidev.service.carbon;

import com.fiabilidev.dto.carbon.in.ApiCredentials;
import com.fiabilidev.dto.carbon.in.ElectricityEstimateRequest;
import com.fiabilidev.dto.carbon.in.VehicleEstimateByModelRequest;
import com.fiabilidev.dto.carbon.in.VehicleEstimateByTypeRequest;
import com.fiabilidev.dto.carbon.in.FlightEstimateRequest;
import com.fiabilidev.dto.carbon.in.FuelEstimateRequest;
import com.fiabilidev.dto.carbon.out.AirportDetails;
import com.fiabilidev.dto.carbon.out.ApiResponse;
import com.fiabilidev.dto.carbon.out.CarMake;
import com.fiabilidev.dto.carbon.out.ElectricityEstimateResponse;
import com.fiabilidev.dto.carbon.out.FlightEstimateResponse;
import com.fiabilidev.dto.carbon.out.FuelEstimateResponse;
import com.fiabilidev.dto.carbon.out.VehicleEstimateByModelResponse;
import com.fiabilidev.dto.carbon.out.VehicleEstimateByTypeResponse;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.List;


@Service
public class CarbonSutraService {

    @Value("${carbonsutra.api.key}")
    private String primaryApiKey;

    @Value("${carbonsutra.api.key2}")
    private String backupApiKey;

    @Value("${carbonsutra.bearer.token}")
    private String primaryBearerToken;

    @Value("${carbonsutra.bearer.token2}")
    private String backupBearerToken;

    private static final String API_HOST = "carbonsutra1.p.rapidapi.com";
    private static final String API_URL = "https://" + API_HOST;

    private final RestTemplate restTemplate;
    private final CarbonFlightService flightService;
    private final CarbonVehicleService vehicleService;
    
    private boolean useBackupCredentials = false;
    private ApiCredentials primaryCredentials;
    private ApiCredentials backupCredentials;

    public CarbonSutraService(CarbonFlightService flightService, CarbonVehicleService vehicleService) {
        this.restTemplate = new RestTemplate();
        this.flightService = flightService;
        this.vehicleService = vehicleService;
    }

    @PostConstruct
    public void init() {
        this.primaryCredentials = new ApiCredentials(primaryApiKey, primaryBearerToken);
        System.out.println("Primary credentials: " + primaryCredentials);
        this.backupCredentials = new ApiCredentials(backupApiKey, backupBearerToken);
    }

    private ApiCredentials getCurrentCredentials() {
        return useBackupCredentials ? backupCredentials : primaryCredentials;
    }

    private HttpEntity<?> createHttpEntity(String method, MultiValueMap<String, String> payload) {
        HttpHeaders headers = new HttpHeaders();
        ApiCredentials credentials = getCurrentCredentials();
        headers.set("x-rapidapi-key", credentials.getApiKey());
        headers.set("x-rapidapi-host", API_HOST);

        if ("POST".equals(method)) {
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            headers.set("Authorization", "Bearer " + credentials.getBearerToken());
            return new HttpEntity<>(payload, headers);
        }

        return new HttpEntity<>(headers);
    }

    private <T> ApiResponse<T> executeRequest(String endpoint, HttpMethod method,
            MultiValueMap<String, String> payload, 
            ParameterizedTypeReference<ApiResponse<T>> responseType) {
        try {
            HttpEntity<?> entity = createHttpEntity(method.name(), payload);
            System.out.println("Requesting " + API_URL + endpoint + "\nwith method " + method.name()
                    + "\nand payload " + payload + "\nusing credentials " + getCurrentCredentials());
            return restTemplate.exchange(
                API_URL + endpoint,
                method,
                entity,
                responseType
            ).getBody();
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.TOO_MANY_REQUESTS && !useBackupCredentials) {
                System.out.println("Error : switching to backup credentials");
                useBackupCredentials = true;
                return executeRequest(endpoint, method, payload, responseType);
            }
            throw e;
        }
    }

    public ApiResponse<VehicleEstimateByModelResponse> postCarbonEstimateByModel(VehicleEstimateByModelRequest request) {
        String endpoint = "/vehicle_estimate_by_model";
        MultiValueMap<String, String> payload = new LinkedMultiValueMap<>();
        payload.add("vehicle_make", request.getVehicleMake());
        payload.add("vehicle_model", request.getVehicleModel());
        payload.add("distance_value", String.valueOf(request.getDistanceValue()));
        payload.add("distance_unit", request.getDistanceUnit());

        return executeRequest(endpoint, HttpMethod.POST, payload,
                new ParameterizedTypeReference<>() {});
    }

    public ApiResponse<VehicleEstimateByTypeResponse> postCarbonEstimateByType(VehicleEstimateByTypeRequest request) {
        String endpoint = "/vehicle_estimate_by_type";
        MultiValueMap<String, String> payload = new LinkedMultiValueMap<>();
        payload.add("vehicle_type", request.getVehicleType());
        payload.add("fuel_type", request.getFuelType());
        payload.add("distance_value", String.valueOf(request.getDistanceValue()));
        payload.add("distance_unit", request.getDistanceUnit());

        return executeRequest(endpoint, HttpMethod.POST, payload,
                new ParameterizedTypeReference<>() {});
    }

    public ApiResponse<FuelEstimateResponse> postFuelConsumptionEstimate(FuelEstimateRequest request) {
        String endpoint = "/fuel_estimate";
        MultiValueMap<String, String> payload = new LinkedMultiValueMap<>();
        payload.add("fuel_usage", request.getFuelUsage());
        payload.add("fuel_name", request.getFuelName());
        payload.add("fuel_value", String.valueOf(request.getFuelValue()));

        return executeRequest(endpoint, HttpMethod.POST, payload,
                new ParameterizedTypeReference<>() {});
    }

    public ApiResponse<ElectricityEstimateResponse> postElectricityUsageEstimate(ElectricityEstimateRequest request) {
        String endpoint = "/electricity_estimate";
        MultiValueMap<String, String> payload = new LinkedMultiValueMap<>();
        payload.add("electricity_unit", request.getElectricityUnit());
        payload.add("electricity_value", String.valueOf(request.getElectricityValue()));
        payload.add("country_name", request.getCountryName());

        return executeRequest(endpoint, HttpMethod.POST, payload,
                new ParameterizedTypeReference<>() {});
    }

    public ApiResponse<FlightEstimateResponse> postFlightTravelEstimate(FlightEstimateRequest request) {
        String endpoint = "/flight_estimate";
        MultiValueMap<String, String> payload = new LinkedMultiValueMap<>();
        payload.add("iata_airport_from", request.getIataFrom());
        payload.add("iata_airport_to", request.getIataTo());
        payload.add("flight_class", request.getFlightClass());
        payload.add("number_of_passengers", String.valueOf(request.getPassengers()));

        return executeRequest(endpoint, HttpMethod.POST, payload,
                new ParameterizedTypeReference<>() {});
    }


    public List<CarMake> getLocalVehicleBrands() {
        return vehicleService.getLocalVehicleBrands();
    }

    public List<String> getLocalVehicleModels(String make) {
        return vehicleService.getLocalVehicleModels(make);
    }

    public List<String> getIataCodesForCountry(String country) {
        return flightService.getIataCodesForCountry(country);
    }

    public AirportDetails getAirportDetailsByIata(String iataCode) {
        return flightService.getAirportDetailsByIata(iataCode);
    }
}