package com.fiabilidev.service.carbon;

import com.fiabilidev.dto.carbon.out.CarMake;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarbonVehicleServiceTest {

    private CarbonVehicleService carbonVehicleService;

    @BeforeEach
    void setUp() {
        // Initialize the service before each test
        carbonVehicleService = new CarbonVehicleService();
    }

    @Test
    void testGetLocalVehicleBrands() {
        // Act
        List<CarMake> carMakes = carbonVehicleService.getLocalVehicleBrands();

        // Assert
        assertNotNull(carMakes, "The list of car makes should not be null");
        assertFalse(carMakes.isEmpty(), "The list of car makes should not be empty");
    }

    @Test
    void testGetLocalVehicleModels() {
        // Arrange
        String validMake = "Toyota"; // Ensure this make exists in carModels.json
        String invalidMake = "NonExistentBrand";

        // Act
        List<String> modelsForValidMake = carbonVehicleService.getLocalVehicleModels(validMake);
        List<String> modelsForInvalidMake = carbonVehicleService.getLocalVehicleModels(invalidMake);

        // Assert
        assertNotNull(modelsForValidMake, "The list of models for a valid make should not be null");
        assertFalse(modelsForValidMake.isEmpty(), "The list of models for a valid make should not be empty");

        assertNotNull(modelsForInvalidMake, "The list of models for an invalid make should not be null");
        assertTrue(modelsForInvalidMake.isEmpty(), "The list of models for an invalid make should be empty");
    }
}