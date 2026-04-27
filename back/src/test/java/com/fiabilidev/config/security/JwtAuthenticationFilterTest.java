package com.fiabilidev.config.security;

import com.fiabilidev.utils.TokenUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.MockedStatic;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class JwtAuthenticationFilterTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private FilterChain filterChain;

    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        jwtAuthenticationFilter = new JwtAuthenticationFilter();
    }

    @Test
    void doFilterInternal_shouldAuthenticateWhenTokenIsValid() throws ServletException, IOException {
        // Arrange
        String validToken = "validToken";
        String header = "Bearer " + validToken;
        when(request.getHeader("Authorization")).thenReturn(header);

        try (MockedStatic<TokenUtil> mockedTokenUtil = mockStatic(TokenUtil.class)) {
            mockedTokenUtil.when(() -> TokenUtil.isTokenValid(validToken)).thenReturn(true);
            mockedTokenUtil.when(() -> TokenUtil.extractUsername(validToken)).thenReturn("testUser");
            mockedTokenUtil.when(() -> TokenUtil.extractRole(validToken)).thenReturn("ROLE_USER");

            // Act
            jwtAuthenticationFilter.doFilterInternal(request, response, filterChain);

            // Assert
            verify(filterChain, times(1)).doFilter(request, response);
            UsernamePasswordAuthenticationToken authentication =
                    (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
            assertThat(authentication).isNotNull();
            assertThat(authentication.getName()).isEqualTo("testUser");
            assertThat(authentication.getAuthorities())
                    .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_USER"));
        }
    }

    @Test
    void doFilterInternal_shouldClearContextWhenTokenIsInvalid() throws ServletException, IOException {
        // Arrange
        String invalidToken = "invalidToken";
        String header = "Bearer " + invalidToken;
        when(request.getHeader("Authorization")).thenReturn(header);

        try (MockedStatic<TokenUtil> mockedTokenUtil = mockStatic(TokenUtil.class)) {
            mockedTokenUtil.when(() -> TokenUtil.isTokenValid(invalidToken)).thenReturn(false);

            // Act
            jwtAuthenticationFilter.doFilterInternal(request, response, filterChain);

            // Assert
            verify(filterChain, times(1)).doFilter(request, response);
            assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
        }
    }

    @Test
    void doFilterInternal_shouldDoNothingWhenNoAuthorizationHeader() throws ServletException, IOException {
        // Arrange
        when(request.getHeader("Authorization")).thenReturn(null);

        // Act
        jwtAuthenticationFilter.doFilterInternal(request, response, filterChain);

        // Assert
        verify(filterChain, times(1)).doFilter(request, response);
        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
    }
}