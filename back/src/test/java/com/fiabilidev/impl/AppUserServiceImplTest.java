package com.fiabilidev.impl;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppClientRegistrationDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.impl.users.AppUserServiceImpl;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.record.LoginRequest;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.service.users.UserMapperStrategyFactory;
import com.fiabilidev.service.users.UserStrategy;
import com.fiabilidev.utils.TokenUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Map;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.mockStatic;

class AppUserServiceImplTest {

    @Mock
    private AppUserRepository appUserRepository;

    @Mock
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Mock
    private UserMapperStrategyFactory userMapperStrategyFactory;

    @Mock
    private DtoMapper dtoMapper;

    @Mock
    private UserStrategy userStrategy;

    @InjectMocks
    private AppUserServiceImpl appUserService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void registerUser_shouldRegisterSuccessfully() {
        AppClientRegistrationDTO registrationDTO = new AppClientRegistrationDTO(
                "testUser", "password", "test@mail.com", "1234567890",
                UserRole.ROLE_CLIENT, "Test Address", "FirstName", "LastName");

        AppClient savedClient = new AppClient("testUser", "hashedPassword", "FirstName",
                "LastName", "1234567890", "test@mail.com",
                UserRole.ROLE_CLIENT, "Test Address");

        AppClientDTO clientDTO = new AppClientDTO(1L, "testUser", "FirstName", "LastName",
                "test@mail.com", "1234567890", "Test Address", UserRole.ROLE_CLIENT);

        when(appUserRepository.existsAppUserByLogin("testUser")).thenReturn(false);
        when(appUserRepository.existsAppUserByEmail("test@mail.com")).thenReturn(false);
        when(bCryptPasswordEncoder.encode("password")).thenReturn("hashedPassword");
        when(appUserRepository.save(any(AppClient.class))).thenReturn(savedClient);
        when(dtoMapper.toAppClientDTO(savedClient)).thenReturn(clientDTO);

        AppClientDTO result = appUserService.registerUser(registrationDTO);

        assertNotNull(result);
        assertEquals("testUser", result.getLogin());
        assertEquals("FirstName", result.getFirstName());
        verify(appUserRepository).save(any(AppClient.class));
    }

    @Test
    void registerUser_shouldThrowExceptionWhenLoginExists() {
        AppClientRegistrationDTO registrationDTO = new AppClientRegistrationDTO(
                "testUser", "password", "test@mail.com", "1234567890",
                UserRole.ROLE_CLIENT, "Test Address", "FirstName", "LastName");

        when(appUserRepository.existsAppUserByLogin("testUser")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> appUserService.registerUser(registrationDTO));

        assertEquals("Ce login est déjà utilisé", exception.getMessage());
        verify(appUserRepository, never()).save(any());
    }

    @Test
    void login_shouldReturnTokenAndUserDTO() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest("test@mail.com", "password");

        AppUser appUser = new AppUser("testUser", "hashedPassword", "test@mail.com",
                UserRole.ROLE_CLIENT, "Test Address");
        AppUserDTO userDTO = new AppUserDTO(1L, "testUser", "test@mail.com", UserRole.ROLE_CLIENT,
                "Test Address");

        // Mock repository and dependencies
        when(appUserRepository.findAppUserByEmail("test@mail.com")).thenReturn(appUser);
        when(bCryptPasswordEncoder.matches("password", "hashedPassword")).thenReturn(true);
        when(userMapperStrategyFactory.getStrategy(UserRole.ROLE_CLIENT)).thenReturn(userStrategy);
        when(userStrategy.toDTO(appUser, dtoMapper)).thenReturn(userDTO);

        // Mock static method TokenUtil.generateToken
        try (MockedStatic<TokenUtil> mockedTokenUtil = mockStatic(TokenUtil.class)) {
            mockedTokenUtil.when(() -> TokenUtil.generateToken("test@mail.com", "ROLE_CLIENT"))
                    .thenReturn("mockedToken");

            // Act
            Map<String, Object> result = appUserService.login(loginRequest);

            // Assert
            assertNotNull(result);
            assertEquals("mockedToken", result.get("token"));
            assertEquals(userDTO, result.get("user"));
        }

        // Verify mocks
        verify(appUserRepository, times(1)).findAppUserByEmail("test@mail.com");
        verify(bCryptPasswordEncoder, times(1)).matches("password", "hashedPassword");
        verify(userMapperStrategyFactory, times(1)).getStrategy(UserRole.ROLE_CLIENT);
        verify(userStrategy, times(1)).toDTO(appUser, dtoMapper);
    }

    @Test
    void login_shouldThrowExceptionWhenInvalidCredentials() {
        LoginRequest loginRequest = new LoginRequest("test@mail.com", "wrongPassword");
        AppUser appUser = new AppUser("testUser", "hashedPassword", "test@mail.com",
                UserRole.ROLE_CLIENT, "Test Address");

        when(appUserRepository.findAppUserByEmail("test@mail.com")).thenReturn(appUser);
        when(bCryptPasswordEncoder.matches("wrongPassword", "hashedPassword"))
                .thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> appUserService.login(loginRequest));

        assertEquals("Email ou mot de passe incorrect", exception.getMessage());
    }

    @Test
    void login_shouldThrowExceptionWhenUserNotFound() {
        LoginRequest loginRequest = new LoginRequest("notfound@mail.com", "password");
        when(appUserRepository.findAppUserByEmail("notfound@mail.com")).thenReturn(null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> appUserService.login(loginRequest));

        assertEquals("Email ou mot de passe incorrect", exception.getMessage());
    }
}