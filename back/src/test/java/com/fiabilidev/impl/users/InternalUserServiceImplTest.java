package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.service.users.UserMapperStrategyFactory;
import com.fiabilidev.service.users.UserStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.openMocks;

class InternalUserServiceImplTest {

    @Mock
    private DtoMapper dtoMapper;

    @Mock
    private AppUserRepository appUserRepository;

    @Mock
    private UserMapperStrategyFactory userMapperStrategyFactory;

    @InjectMocks
    private InternalUserServiceImpl internalUserService;

    @BeforeEach
    void setUp() {
        openMocks(this);
    }

    /**
     * Test pour vérifier que tous les clients sont récupérés correctement.
     */
    @Test
    void getAllClients_shouldReturnAllClients() {
        // Arrange
        AppClient client = new AppClient("client", "password", "John", "Doe", "client@example.com",
                "+123456789", UserRole.ROLE_CLIENT, "123 Client Street");
        AppClientDTO clientDTO = new AppClientDTO(1L, "client", "John", "Doe", "client@example.com",
                "+123456789", "123 Client Street", UserRole.ROLE_CLIENT);

        when(appUserRepository.findAll()).thenReturn(Collections.singletonList(client));
        when(dtoMapper.toAppClientDTO(client)).thenReturn(clientDTO);

        // Act
        List<AppClientDTO> result = internalUserService.getAllClients();

        // Assert
        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(clientDTO);
        verify(appUserRepository, times(1)).findAll();
        verify(dtoMapper, times(1)).toAppClientDTO(client);
    }


    /**
     * Test pour vérifier qu'une exception est levée si l'utilisateur n'est pas trouvé.
     */
    @Test
    void updateUser_shouldThrowExceptionWhenUserNotFound() {
        // Arrange
        Long userId = 1L;
        AppUserDTO updatedData = new AppUserDTO();

        when(appUserRepository.findById(userId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> internalUserService.updateUser(userId, updatedData));
        verify(appUserRepository, times(1)).findById(userId);
    }
}