package com.fiabilidev.controller.users;

import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppInternalUserRegistrationDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.service.users.AppAdminService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AppAdminControllerTest {

    @Mock
    private AppAdminService appAdminService;

    @InjectMocks
    private AppAdminController appAdminController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterInternalUser_Success() {
        AppInternalUserRegistrationDTO registrationDTO = new AppInternalUserRegistrationDTO();
        AppInternalUserDTO internalUserDTO = new AppInternalUserDTO();

        when(appAdminService.registerAppInternalUser(registrationDTO)).thenReturn(internalUserDTO);

        ResponseEntity<?> response = appAdminController.registerInternalUser(registrationDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(internalUserDTO, response.getBody());
        verify(appAdminService, times(1)).registerAppInternalUser(registrationDTO);
    }

    @Test
    void testRegisterInternalUser_BadRequest() {
        AppInternalUserRegistrationDTO registrationDTO = new AppInternalUserRegistrationDTO();

        when(appAdminService.registerAppInternalUser(registrationDTO)).thenThrow(new IllegalArgumentException("Invalid data"));

        ResponseEntity<?> response = appAdminController.registerInternalUser(registrationDTO);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid data", response.getBody());
        verify(appAdminService, times(1)).registerAppInternalUser(registrationDTO);
    }

    @Test
    void testGetAllUsers_Success() {
        List<AppUserDTO> users = Arrays.asList(new AppUserDTO(), new AppUserDTO());

        when(appAdminService.getAllUsers()).thenReturn(users);

        ResponseEntity<?> response = appAdminController.getAllUsers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(users, response.getBody());
        verify(appAdminService, times(1)).getAllUsers();
    }

    @Test
    void testGetAllInternalUsers_Success() {
        List<AppInternalUserDTO> internalUsers = Arrays.asList(new AppInternalUserDTO(), new AppInternalUserDTO());

        when(appAdminService.getAllInternalUsers()).thenReturn(internalUsers);

        ResponseEntity<?> response = appAdminController.getAllInternalUsers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(internalUsers, response.getBody());
        verify(appAdminService, times(1)).getAllInternalUsers();
    }

    @Test
    void testGetInternalUserById_Success() {
        Long id = 1L;
        AppInternalUserDTO internalUserDTO = new AppInternalUserDTO();

        when(appAdminService.getInternalUserById(id)).thenReturn(internalUserDTO);

        ResponseEntity<?> response = appAdminController.getInternalUserById(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(internalUserDTO, response.getBody());
        verify(appAdminService, times(1)).getInternalUserById(id);
    }

    @Test
    void testGetInternalUserById_BadRequest() {
        Long id = 1L;

        when(appAdminService.getInternalUserById(id)).thenThrow(new IllegalArgumentException("User not found"));

        ResponseEntity<?> response = appAdminController.getInternalUserById(id);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("User not found", response.getBody());
        verify(appAdminService, times(1)).getInternalUserById(id);
    }

    @Test
    void testUpdateUser_Success() {
        Long id = 1L;
        AppUserDTO updatedData = new AppUserDTO();
        AppUserDTO updatedUser = new AppUserDTO();

        when(appAdminService.updateUser(id, updatedData)).thenReturn(updatedUser);

        AppUserDTO response = appAdminController.updateUser(id, updatedData);

        assertEquals(updatedUser, response);
        verify(appAdminService, times(1)).updateUser(id, updatedData);
    }

    @Test
    void testDeleteUser_Success() {
        Long id = 1L;

        doNothing().when(appAdminService).deleteUser(id);

        ResponseEntity<HttpStatus> response = appAdminController.deleteUser(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(appAdminService, times(1)).deleteUser(id);
    }

    @Test
    void testDeleteUser_BadRequest() {
        Long id = 1L;

        doThrow(new IllegalArgumentException("User not found")).when(appAdminService).deleteUser(id);

        ResponseEntity<HttpStatus> response = appAdminController.deleteUser(id);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(appAdminService, times(1)).deleteUser(id);
    }

    @Test
    void testCreateInternalUser_Success() {
        AppInternalUserRegistrationDTO registrationDTO = new AppInternalUserRegistrationDTO();
        AppInternalUserDTO internalUserDTO = new AppInternalUserDTO();

        when(appAdminService.createInternalUser(registrationDTO)).thenReturn(internalUserDTO);

        ResponseEntity<?> response = appAdminController.createInternalUser(registrationDTO);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(internalUserDTO, response.getBody());
        verify(appAdminService, times(1)).createInternalUser(registrationDTO);
    }

    @Test
    void testCreateInternalUser_BadRequest() {
        AppInternalUserRegistrationDTO registrationDTO = new AppInternalUserRegistrationDTO();

        when(appAdminService.createInternalUser(registrationDTO)).thenThrow(new IllegalArgumentException("Invalid data"));

        ResponseEntity<?> response = appAdminController.createInternalUser(registrationDTO);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid data", response.getBody());
        verify(appAdminService, times(1)).createInternalUser(registrationDTO);
    }

    @Test
    void testGetAllUsers_BadRequest() {
        when(appAdminService.getAllUsers()).thenThrow(new IllegalArgumentException("Error fetching users"));

        ResponseEntity<?> response = appAdminController.getAllUsers();

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Error fetching users", response.getBody());
        verify(appAdminService, times(1)).getAllUsers();
    }

    @Test
    void testGetAllInternalUsers_BadRequest() {
        when(appAdminService.getAllInternalUsers()).thenThrow(new IllegalArgumentException("Error fetching internal users"));

        ResponseEntity<?> response = appAdminController.getAllInternalUsers();

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Error fetching internal users", response.getBody());
        verify(appAdminService, times(1)).getAllInternalUsers();
    }

    @Test
    void testUpdateUser_BadRequest() {
        Long id = 1L;
        AppUserDTO updatedData = new AppUserDTO();

        when(appAdminService.updateUser(id, updatedData)).thenThrow(new IllegalArgumentException("Invalid user data"));

        try {
            appAdminController.updateUser(id, updatedData);
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid user data", e.getMessage());
     }
    
        verify(appAdminService, times(1)).updateUser(id, updatedData);
    }
}