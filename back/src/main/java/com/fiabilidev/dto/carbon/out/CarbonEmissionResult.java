package com.fiabilidev.dto.carbon.out;

import lombok.Data;

@Data
public class CarbonEmissionResult {
    private double co2e_gm;
    private double co2e_kg;
    private double co2e_mt;
    private double co2e_lb;
}
