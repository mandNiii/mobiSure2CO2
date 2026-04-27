package com.fiabilidev.controller.users;

import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppClientRegistrationDTO;
import com.fiabilidev.record.LoginRequest;
import com.fiabilidev.service.users.AppUserService;
import com.fiabilidev.service.users.PasswordResetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class AppUserControllerTest {

    @Mock
    private AppUserService appUserService;

    @Mock
    private PasswordResetService passwordResetService;

    @InjectMocks
    private AppUserController appUserController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegister_Success() {
        AppClientRegistrationDTO registrationDTO = new AppClientRegistrationDTO();
        AppClientDTO clientDTO = new AppClientDTO();

        when(appUserService.registerUser(registrationDTO)).thenReturn(clientDTO);

        ResponseEntity<?> response = appUserController.register(registrationDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(clientDTO, response.getBody());
        verify(appUserService, times(1)).registerUser(registrationDTO);
    }

    @Test
    void testRegister_BadRequest() {
        AppClientRegistrationDTO registrationDTO = new AppClientRegistrationDTO();

        when(appUserService.registerUser(registrationDTO)).thenThrow(new IllegalArgumentException("Invalid data"));

        ResponseEntity<?> response = appUserController.register(registrationDTO);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid data", response.getBody());
        verify(appUserService, times(1)).registerUser(registrationDTO);
    }

    @Test
    void testLogin_Success() {
        LoginRequest loginRequest = new LoginRequest("email@example.com", "password");
        Map<String, Object> loginResponse = new HashMap<>();
        loginResponse.put("token", "sample-token");

        when(appUserService.login(loginRequest)).thenReturn(loginResponse);

        ResponseEntity<?> response = appUserController.login(loginRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(loginResponse, response.getBody());
        verify(appUserService, times(1)).login(loginRequest);
    }

    @Test
    void testLogin_BadRequest() {
        LoginRequest loginRequest = new LoginRequest("email@example.com", "password");

        when(appUserService.login(loginRequest)).thenThrow(new IllegalArgumentException("Invalid credentials"));

        ResponseEntity<?> response = appUserController.login(loginRequest);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid credentials", response.getBody());
        verify(appUserService, times(1)).login(loginRequest);
    }

    @Test
    void testChangePassword_BadRequest() {
        Map<String, Object> request = new HashMap<>();
        request.put("token", "valid-token");
        request.put("userId", 1L);
        request.put("newPassword", "newPassword");

        when(appUserService.findById(1L)).thenThrow(new IllegalArgumentException("User not found"));

        ResponseEntity<?> response = appUserController.changePassword(request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("User not found", response.getBody());
        verify(appUserService, times(1)).findById(1L);
    }

    @Test
    void testResetPassword_Success() {
        Map<String, String> request = new HashMap<>();
        request.put("userEmail", "email@example.com");

        doNothing().when(passwordResetService).resetPassword("email@example.com");

        ResponseEntity<String> response = appUserController.resetPassword(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("If the email exists, a reset link has been sent.", response.getBody());
        verify(passwordResetService, times(1)).resetPassword("email@example.com");
    }

    @Test
    void testResetPassword_BadRequest() {
        Map<String, String> request = new HashMap<>();
        request.put("userEmail", "");

        ResponseEntity<String> response = appUserController.resetPassword(request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Email is required.", response.getBody());
        verify(passwordResetService, never()).resetPassword(anyString());
    }
}
