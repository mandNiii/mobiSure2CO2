package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppAdmin;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppAdminDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AdminStrategyTest {

    @Mock
    private DtoMapper dtoMapper = mock(DtoMapper.class);

    private final AdminStrategy adminStrategy = new AdminStrategy();

    /**
     * Test pour vérifier que la méthode `toDTO` convertit correctement un `AppAdmin` en `AppAdminDTO`.
     */
    @Test
    void toDTO_shouldConvertAppAdminToAppAdminDTO() {
        // Arrange
        AppAdmin appAdmin = new AppAdmin("admin", "password", "John", "Doe", "admin@example.com",
                UserRole.ROLE_ADMIN, "123 Admin Street", "+123456789");
        AppAdminDTO appAdminDTO = new AppAdminDTO(1L, "admin", "John", "Doe", "admin@example.com",
                UserRole.ROLE_ADMIN, "123 Admin Street", 100L);

        when(dtoMapper.toAppAdminDTO(appAdmin)).thenReturn(appAdminDTO);

        // Act
        AppAdminDTO result = adminStrategy.toDTO(appAdmin, dtoMapper);

        // Assert
        assertThat(result).isEqualTo(appAdminDTO);
    }

    /**
     * Test pour vérifier que la méthode `updateByAdmin` lève une exception pour un admin.
     */
    @Test
    void updateByAdmin_shouldThrowUnsupportedOperationException() {
        // Arrange
        AppUser existingUser = new AppAdmin();
        AppUserDTO updatedData = new AppUserDTO();

        // Act & Assert
        assertThrows(UnsupportedOperationException.class,
                () -> adminStrategy.updateByAdmin(existingUser, updatedData),
                "There is no update possible for an admin user.");
    }

    /**
     * Test pour vérifier que la méthode `supports` retourne `true` pour le rôle `ROLE_ADMIN`.
     */
    @Test
    void supports_shouldReturnTrueForAdminRole() {
        // Act
        boolean result = adminStrategy.supports(UserRole.ROLE_ADMIN);

        // Assert
        assertThat(result).isTrue();
    }

    /**
     * Test pour vérifier que la méthode `supports` retourne `false` pour un autre rôle.
     */
    @Test
    void supports_shouldReturnFalseForNonAdminRole() {
        // Act
        boolean result = adminStrategy.supports(UserRole.ROLE_CLIENT);

        // Assert
        assertThat(result).isFalse();
    }
}