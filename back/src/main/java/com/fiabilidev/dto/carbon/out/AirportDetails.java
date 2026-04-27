package com.fiabilidev.dto.carbon.out;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AirportDetails {

    @JsonProperty("IATA")
    private String iata;

    @JsonProperty("ICAO")
    private String icao;

    @JsonProperty("Nom")
    private String name;

    @JsonProperty("Ville")
    private String city;

    @JsonProperty("Pays")
    private String country;

    @JsonProperty("Latitude")
    private Double latitude;

    @JsonProperty("Longitude")
    private Double longitude;

    @JsonProperty("Altitude")
    private Double altitude;

    @JsonProperty("Décalage Fuseau")
    private String timeZoneOffset;

    @JsonProperty("DST")
    private String dst;

    @JsonProperty("Fuseau Horaire")
    private String timeZone;

    @JsonProperty("Type")
    private String type;

    @JsonProperty("Source")
    private String source;
}
