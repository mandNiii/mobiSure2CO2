package com.fiabilidev.controller.carbon;

import com.fiabilidev.dto.carbon.in.*;
import com.fiabilidev.dto.carbon.out.*;
import com.fiabilidev.service.carbon.CarbonSutraService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CarbonEstimateControllerTest {

    @Mock
    private CarbonSutraService carbonSutraService;

    @InjectMocks
    private CarbonEstimateController carbonEstimateController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetVehicleBrands_Success() {
        List<CarMake> mockBrands = Arrays.asList(new CarMake(), new CarMake());
        when(carbonSutraService.getLocalVehicleBrands()).thenReturn(mockBrands);

        ResponseEntity<List<CarMake>> response = carbonEstimateController.getVehicleBrands();

        assertEquals(mockBrands, response.getBody());
        verify(carbonSutraService, times(1)).getLocalVehicleBrands();
    }

    @Test
    void testGetVehicleModels_Success() {
        String make = "Toyota";
        List<String> mockModels = Arrays.asList("Corolla", "Camry");
        when(carbonSutraService.getLocalVehicleModels(make)).thenReturn(mockModels);

        ResponseEntity<List<String>> response = carbonEstimateController.getVehicleModels(make);

        assertEquals(mockModels, response.getBody());
        verify(carbonSutraService, times(1)).getLocalVehicleModels(make);
    }

    @Test
    void testGetIataCodesForCountry_Success() {
        String country = "France";
        List<String> mockIataCodes = Arrays.asList("CDG", "ORY");
        when(carbonSutraService.getIataCodesForCountry(country)).thenReturn(mockIataCodes);

        ResponseEntity<List<String>> response = carbonEstimateController.getIataCodesForCountry(country);

        assertEquals(mockIataCodes, response.getBody());
        verify(carbonSutraService, times(1)).getIataCodesForCountry(country);
    }

    @Test
    void testGetAirportDetails_Success() {
        String iata = "CDG";
        AirportDetails mockDetails = new AirportDetails();
        when(carbonSutraService.getAirportDetailsByIata(iata)).thenReturn(mockDetails);

        ResponseEntity<AirportDetails> response = carbonEstimateController.getAirportDetails(iata);

        assertEquals(mockDetails, response.getBody());
        verify(carbonSutraService, times(1)).getAirportDetailsByIata(iata);
    }

    @Test
    void testEstimateByVehicleModel_Success() {
        VehicleEstimateByModelRequest request = new VehicleEstimateByModelRequest();
        ApiResponse<VehicleEstimateByModelResponse> mockResponse = new ApiResponse<>();
        when(carbonSutraService.postCarbonEstimateByModel(request)).thenReturn(mockResponse);

        ResponseEntity<ApiResponse<VehicleEstimateByModelResponse>> response =
                carbonEstimateController.estimateByVehicleModel(request);

        assertEquals(mockResponse, response.getBody());
        verify(carbonSutraService, times(1)).postCarbonEstimateByModel(request);
    }

    @Test
    void testEstimateByVehicleType_Success() {
        VehicleEstimateByTypeRequest request = new VehicleEstimateByTypeRequest();
        ApiResponse<VehicleEstimateByTypeResponse> mockResponse = new ApiResponse<>();
        when(carbonSutraService.postCarbonEstimateByType(request)).thenReturn(mockResponse);

        ResponseEntity<ApiResponse<VehicleEstimateByTypeResponse>> response =
                carbonEstimateController.estimateByVehicleType(request);

        assertEquals(mockResponse, response.getBody());
        verify(carbonSutraService, times(1)).postCarbonEstimateByType(request);
    }

    @Test
    void testEstimateFuelConsumption_Success() {
        FuelEstimateRequest request = new FuelEstimateRequest();
        ApiResponse<FuelEstimateResponse> mockResponse = new ApiResponse<>();
        when(carbonSutraService.postFuelConsumptionEstimate(request)).thenReturn(mockResponse);

        ResponseEntity<ApiResponse<FuelEstimateResponse>> response =
                carbonEstimateController.estimateFuelConsumption(request);

        assertEquals(mockResponse, response.getBody());
        verify(carbonSutraService, times(1)).postFuelConsumptionEstimate(request);
    }

    @Test
    void testEstimateElectricityUsage_Success() {
        ElectricityEstimateRequest request = new ElectricityEstimateRequest();
        ApiResponse<ElectricityEstimateResponse> mockResponse = new ApiResponse<>();
        when(carbonSutraService.postElectricityUsageEstimate(request)).thenReturn(mockResponse);

        ResponseEntity<ApiResponse<ElectricityEstimateResponse>> response =
                carbonEstimateController.estimateElectricityUsage(request);

        assertEquals(mockResponse, response.getBody());
        verify(carbonSutraService, times(1)).postElectricityUsageEstimate(request);
    }

    @Test
    void testEstimateFlightTravel_Success() {
        FlightEstimateRequest request = new FlightEstimateRequest();
        ApiResponse<FlightEstimateResponse> mockResponse = new ApiResponse<>();
        when(carbonSutraService.postFlightTravelEstimate(request)).thenReturn(mockResponse);

        ResponseEntity<ApiResponse<FlightEstimateResponse>> response =
                carbonEstimateController.estimateFlightTravel(request);

        assertEquals(mockResponse, response.getBody());
        verify(carbonSutraService, times(1)).postFlightTravelEstimate(request);
    }
}
