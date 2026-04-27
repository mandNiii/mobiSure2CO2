package com.fiabilidev.config.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.cors.CorsConfigurationSource;

import static org.assertj.core.api.Assertions.assertThat;

class SecurityConfigTest {

    private SecurityConfig securityConfig;

    @BeforeEach
    void setUp() {
        securityConfig = new SecurityConfig();

        // Inject the frontendUrl value manually
        ReflectionTestUtils.setField(securityConfig, "frontendUrl", "http://localhost:3000");
    }

    @Test
    void corsConfigurationSource_shouldReturnValidCorsConfiguration() {
        // Act
        CorsConfigurationSource corsConfigurationSource = securityConfig.corsConfigurationSource();

        // Assert
        assertThat(corsConfigurationSource).isNotNull();
    }

    @Test
    void passwordEncoder_shouldReturnBCryptPasswordEncoder() {
        // Act
        BCryptPasswordEncoder passwordEncoder = securityConfig.passwordEncoder();

        // Assert
        assertThat(passwordEncoder).isNotNull();
        assertThat(passwordEncoder.encode("test")).isNotEmpty();
    }
}