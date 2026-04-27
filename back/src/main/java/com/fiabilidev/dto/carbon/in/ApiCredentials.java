package com.fiabilidev.dto.carbon.in;

import lombok.Data;

@Data
public class ApiCredentials {
    private final String apiKey;
    private final String bearerToken;
}
