package com.fiabilidev.controller.users;

import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.service.users.InternalUserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class InternalUserControllerTest {

    @Mock
    private InternalUserService internalUserService;

    @InjectMocks
    private InternalUserController internalUserController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAppClients_Success() {
        // Arrange
        List<AppClientDTO> mockClients = Arrays.asList(new AppClientDTO(), new AppClientDTO());
        when(internalUserService.getAllClients()).thenReturn(mockClients);

        // Act
        List<AppClientDTO> response = internalUserController.getAppClients();

        // Assert
        assertEquals(mockClients, response);
        verify(internalUserService, times(1)).getAllClients();
    }

    @Test
    void testUpdateUser_Success() {
        // Arrange
        Long userId = 1L;
        AppUserDTO updatedData = new AppUserDTO();
        AppUserDTO updatedUser = new AppUserDTO();
        when(internalUserService.updateUser(userId, updatedData)).thenReturn(updatedUser);

        // Act
        AppUserDTO response = internalUserController.updateUser(userId, updatedData);

        // Assert
        assertEquals(updatedUser, response);
        verify(internalUserService, times(1)).updateUser(userId, updatedData);
    }

    @Test
    void testUpdateUser_BadRequest() {
        // Arrange
        Long userId = 1L;
        AppUserDTO updatedData = new AppUserDTO();
        when(internalUserService.updateUser(userId, updatedData))
                .thenThrow(new IllegalArgumentException("Invalid user data"));

        // Act & Assert
        try {
            internalUserController.updateUser(userId, updatedData);
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid user data", e.getMessage());
        }
        verify(internalUserService, times(1)).updateUser(userId, updatedData);
    }
}
