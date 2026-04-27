package com.fiabilidev.service.carbon;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fiabilidev.dto.carbon.out.CarMake;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class CarbonVehicleService {
    private final List<CarMake> carMakes;
    private final Map<String, List<String>> carModels;

    public CarbonVehicleService() {
        var objectMapper = new ObjectMapper();

        try {
            var carMakesStream = new ClassPathResource("data/carMakes.json").getInputStream();
            this.carMakes = Arrays.asList(objectMapper.readValue(carMakesStream, CarMake[].class));

            var carModelsStream = new ClassPathResource("data/carModels.json").getInputStream();
            this.carModels = objectMapper.readValue(carModelsStream,
                    new TypeReference<>() {});

        } catch (IOException e) {
            log.error("Erreur lors du chargement des données de véhicules", e);
            throw new RuntimeException("Impossible de charger les données de véhicules", e);
        }
    }

    public List<CarMake> getLocalVehicleBrands() {
        return carMakes;
    }

    public List<String> getLocalVehicleModels(String make) {
        return carModels.getOrDefault(make, Collections.emptyList());
    }
}