package com.fiabilidev.service.carbon;

import com.fiabilidev.dto.carbon.out.AirportDetails;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarbonFlightServiceTest {

    private CarbonFlightService carbonFlightService;

    @BeforeEach
    void setUp() {
        // Initialize the service before each test
        carbonFlightService = new CarbonFlightService();
    }

    @Test
    void testGetIataCodesForCountry() {
        // Arrange
        String validCountry = "France"; // Ensure this country exists in iataByCountry.json
        String invalidCountry = "NonExistentCountry";

        // Act
        List<String> iataCodesForValidCountry = carbonFlightService.getIataCodesForCountry(validCountry);
        List<String> iataCodesForInvalidCountry = carbonFlightService.getIataCodesForCountry(invalidCountry);

        // Assert
        assertNotNull(iataCodesForValidCountry, "The list of IATA codes for a valid country should not be null");
        assertFalse(iataCodesForValidCountry.isEmpty(), "The list of IATA codes for a valid country should not be empty");

        assertNotNull(iataCodesForInvalidCountry, "The list of IATA codes for an invalid country should not be null");
        assertTrue(iataCodesForInvalidCountry.isEmpty(), "The list of IATA codes for an invalid country should be empty");
    }

    @Test
    void testGetAirportDetailsByIata() {
        // Arrange
        String validIataCode = "CDG"; // Ensure this IATA code exists in airportsDetailsByIata.json
        String invalidIataCode = "XYZ";

        // Act
        AirportDetails detailsForValidIata = carbonFlightService.getAirportDetailsByIata(validIataCode);
        AirportDetails detailsForInvalidIata = carbonFlightService.getAirportDetailsByIata(invalidIataCode);

        // Assert
        assertNotNull(detailsForValidIata, "The airport details for a valid IATA code should not be null");
        assertEquals("Charles de Gaulle International Airport", detailsForValidIata.getName(), "The airport name should match the expected value");

        assertNull(detailsForInvalidIata, "The airport details for an invalid IATA code should be null");
    }
}