package com.fiabilidev.controller.users;

import java.util.Map;
import java.util.Objects;

import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.service.users.PasswordResetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppClientRegistrationDTO;
import com.fiabilidev.record.LoginRequest;
import com.fiabilidev.service.users.AppUserService;
import com.fiabilidev.utils.TokenUtil;

/**
 * REST controller for handling user authentication and registration.
 */
@RestController
@RequestMapping("/api/auth")
public class AppUserController {

    private final AppUserService appUserService;

    private final PasswordResetService passwordResetService;

    /**
     * Constructor for AppUserController.
     *
     * @param appUserService the service to handle user operations
     */
    public AppUserController(AppUserService appUserService, PasswordResetService passwordResetService) {
        this.appUserService = appUserService;
        this.passwordResetService = passwordResetService;
    }

    /**
     * Endpoint for registering a new user.
     *
     * @param appClientRegistrationDTO the data transfer object containing user registration details
     * @return a ResponseEntity containing the registered user details or an error message
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AppClientRegistrationDTO appClientRegistrationDTO) {
        try {
            AppClientDTO registeredUser = appUserService.registerUser(appClientRegistrationDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Endpoint for logging in a user.
     *
     * @param loginRequest the data transfer object containing login details
     * @return a ResponseEntity containing the login response or an error message
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Map<String, Object> loginResponse = appUserService.login(loginRequest);
            return ResponseEntity.status(HttpStatus.OK).body(loginResponse);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@RequestBody Map<String, Object> request) {
        try {
            String requestToken = (String) request.get("token");
            Long requestUserId = Long.valueOf(request.get("userId").toString());
            AppUser user = appUserService.findById(requestUserId);
            if (!TokenUtil.isTokenValid(requestToken)
                    || !Objects.equals(TokenUtil.extractUsername(requestToken), user.getEmail())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
            }
            String newPassword = (String) request.get("newPassword");
            String updatedUserRole = appUserService.changePassword(requestUserId, newPassword);
            return ResponseEntity.status(HttpStatus.OK).body(updatedUserRole);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody Map<String, String> request) {
        String userEmail = request.get("userEmail");
        if (userEmail == null || userEmail.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email is required.");
        }
        passwordResetService.resetPassword(userEmail);
        return ResponseEntity.status(HttpStatus.OK).body("If the email exists, a reset link has been sent.");
    }

    /**
     * Endpoint for validating a token.
     *
     * @param token the token to be validated
     * @return a ResponseEntity containing a boolean indicating if the token is valid
     */
    @PostMapping("/validate-token")
    public ResponseEntity<Boolean> isTokenValid(@RequestBody String token) {
        boolean isTokenValid = TokenUtil.isTokenValid(token);
        return ResponseEntity.status(HttpStatus.OK).body(isTokenValid);
    }

}