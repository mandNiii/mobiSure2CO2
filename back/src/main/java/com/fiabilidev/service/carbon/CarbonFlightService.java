package com.fiabilidev.service.carbon;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fiabilidev.dto.carbon.out.AirportDetails;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class CarbonFlightService {
    private final Map<String, List<String>> iataByCountry;
    private final Map<String, AirportDetails> airportsDetails;

    public CarbonFlightService() {
        var objectMapper = new ObjectMapper();

        try {
            var iataStream = new ClassPathResource("data/iataByCountry.json").getInputStream();
            this.iataByCountry = objectMapper.readValue(iataStream,
                    new TypeReference<>() {});

            var airportsStream = new ClassPathResource("data/airportsDetailsByIata.json").getInputStream();
            this.airportsDetails = objectMapper.readValue(airportsStream,
                    new TypeReference<>() {});

        } catch (IOException e) {
            log.error("Erreur lors du chargement des données de vol", e);
            throw new RuntimeException("Impossible de charger les données de vol", e);
        }
    }

    public List<String> getIataCodesForCountry(String country) {
        return iataByCountry.getOrDefault(country, Collections.emptyList());
    }

    public AirportDetails getAirportDetailsByIata(String iataCode) {
        return airportsDetails.get(iataCode);
    }
}