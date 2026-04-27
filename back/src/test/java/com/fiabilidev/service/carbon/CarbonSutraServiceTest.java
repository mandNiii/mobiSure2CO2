package com.fiabilidev.service.carbon;

import com.fiabilidev.dto.carbon.in.*;
import com.fiabilidev.dto.carbon.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class CarbonSutraServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private CarbonFlightService flightService;

    @Mock
    private CarbonVehicleService vehicleService;

    @InjectMocks
    private CarbonSutraService carbonSutraService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        carbonSutraService.init(); // Appel explicite à la méthode init
    }


    /**
     * Test pour vérifier que `getLocalVehicleBrands` fonctionne correctement.
     */
    @Test
    void getLocalVehicleBrands_shouldReturnBrands() {
        // Arrange
        CarMake toyota = new CarMake();
        toyota.setMake("Toyota");

        CarMake honda = new CarMake();
        honda.setMake("Honda");

        List<CarMake> expectedBrands = List.of(toyota, honda);
        when(vehicleService.getLocalVehicleBrands()).thenReturn(expectedBrands);

        // Act
        List<CarMake> result = carbonSutraService.getLocalVehicleBrands();

        // Assert
        assertThat(result).isEqualTo(expectedBrands);
        verify(vehicleService, times(1)).getLocalVehicleBrands();
    }

    /**
     * Test pour vérifier que `getLocalVehicleModels` fonctionne correctement.
     */
    @Test
    void getLocalVehicleModels_shouldReturnModels() {
        // Arrange
        String make = "Toyota";
        List<String> expectedModels = List.of("Corolla", "Camry");
        when(vehicleService.getLocalVehicleModels(make)).thenReturn(expectedModels);

        // Act
        List<String> result = carbonSutraService.getLocalVehicleModels(make);

        // Assert
        assertThat(result).isEqualTo(expectedModels);
        verify(vehicleService, times(1)).getLocalVehicleModels(make);
    }

    /**
     * Test pour vérifier que `getIataCodesForCountry` fonctionne correctement.
     */
    @Test
    void getIataCodesForCountry_shouldReturnIataCodes() {
        // Arrange
        String country = "France";
        List<String> expectedIataCodes = List.of("CDG", "ORY");
        when(flightService.getIataCodesForCountry(country)).thenReturn(expectedIataCodes);

        // Act
        List<String> result = carbonSutraService.getIataCodesForCountry(country);

        // Assert
        assertThat(result).isEqualTo(expectedIataCodes);
        verify(flightService, times(1)).getIataCodesForCountry(country);
    }

    /**
     * Test pour vérifier que `getAirportDetailsByIata` fonctionne correctement.
     */
    @Test
    void getAirportDetailsByIata_shouldReturnAirportDetails() {
        // Arrange
        AirportDetails expectedDetails = new AirportDetails();
        expectedDetails.setIata("CDG");
        expectedDetails.setName("Charles de Gaulle International Airport");

        when(flightService.getAirportDetailsByIata("CDG")).thenReturn(expectedDetails);

        // Act
        AirportDetails result = carbonSutraService.getAirportDetailsByIata("CDG");

        // Assert
        assertThat(result).isEqualTo(expectedDetails);
        verify(flightService, times(1)).getAirportDetailsByIata("CDG");
    }
}