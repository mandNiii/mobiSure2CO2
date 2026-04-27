package com.fiabilidev.controller.users;

import com.fiabilidev.dto.users.AppInternalUserRegistrationDTO;

import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.service.users.AppAdminService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for handling admin's actions
 */
@RestController
@RequestMapping("/api/admin")
public class AppAdminController {

    private final AppAdminService appAdminService;

    public AppAdminController(AppAdminService appAdminService) {
        this.appAdminService = appAdminService;
    }

    @PostMapping("/registerInternalUser")
    public ResponseEntity<?> registerInternalUser(@RequestBody AppInternalUserRegistrationDTO
                                                          appInternalUserRegistrationDTO) {
        try {
            AppInternalUserDTO registeredInternalUser =
                    appAdminService.registerAppInternalUser(appInternalUserRegistrationDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(registeredInternalUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * Get all users
     *
     * @return list of all users
     */
    @GetMapping("/allUsers")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<AppUserDTO> internalUsers = appAdminService.getAllUsers();
            return ResponseEntity.status(HttpStatus.OK).body(internalUsers);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/internalUsers")
    public ResponseEntity<?> getAllInternalUsers() {
        try {
            List<AppInternalUserDTO> internalUsers = appAdminService.getAllInternalUsers();
            return ResponseEntity.status(HttpStatus.OK).body(internalUsers);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/internalUsers/{id}")
    public ResponseEntity<?> getInternalUserById(@PathVariable Long id) {
        try {
            AppInternalUserDTO internalUser = appAdminService.getInternalUserById(id);
            return ResponseEntity.status(HttpStatus.OK).body(internalUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/user/{id}")
    public AppUserDTO updateUser(@PathVariable Long id, @RequestBody AppUserDTO updatedData) {
        return appAdminService.updateUser(id, updatedData);
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable Long id) {
        try {
            appAdminService.deleteUser(id);
            return ResponseEntity.status(HttpStatus.OK).build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PostMapping("internalUser")
    public ResponseEntity<?> createInternalUser
            (@RequestBody AppInternalUserRegistrationDTO appInternalUserRegistrationDTO) {
        try {
            AppInternalUserDTO internalUser = appAdminService.createInternalUser(appInternalUserRegistrationDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(internalUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

}
