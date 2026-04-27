package com.fiabilidev.service.users;

import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.impl.users.AdminStrategy;
import com.fiabilidev.impl.users.ClientStrategy;
import com.fiabilidev.impl.users.InternalUserStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Classe de test pour `UserMapperStrategyFactory`.
 * Ces tests vérifient que la factory retourne les bonnes stratégies en fonction des rôles.
 */
class UserMapperStrategyFactoryTest {

    private UserMapperStrategyFactory userMapperStrategyFactory;

    @Mock
    private AdminStrategy adminStrategy;

    @Mock
    private ClientStrategy clientStrategy;

    @Mock
    private InternalUserStrategy internalUserStrategy;

    @BeforeEach
    void setUp() {
        // Initialisation des mocks avec Mockito
        MockitoAnnotations.openMocks(this);

        // Configuration des mocks pour qu'ils supportent les rôles correspondants
        when(adminStrategy.supports(UserRole.ROLE_ADMIN)).thenReturn(true);
        when(clientStrategy.supports(UserRole.ROLE_CLIENT)).thenReturn(true);
        when(internalUserStrategy.supports(UserRole.ROLE_INTERNAL_USER)).thenReturn(true);

        // Création de la factory avec une liste de stratégies mockées
        userMapperStrategyFactory = new UserMapperStrategyFactory(
                List.of(adminStrategy, clientStrategy, internalUserStrategy)
        );
    }

    /**
     * Test pour vérifier que la stratégie correcte est retournée pour le rôle ADMIN.
     */
    @Test
    void getStrategy_shouldReturnAdminStrategyForAdminRole() {
        // Act
        UserStrategy strategy = userMapperStrategyFactory.getStrategy(UserRole.ROLE_ADMIN);

        // Assert
        assertThat(strategy).isEqualTo(adminStrategy); // Vérifie que la stratégie retournée est correcte
        verify(adminStrategy, times(1)).supports(UserRole.ROLE_ADMIN); // Vérifie que la méthode `supports` a été appelée
    }

    /**
     * Test pour vérifier que la stratégie correcte est retournée pour le rôle CLIENT.
     */
    @Test
    void getStrategy_shouldReturnClientStrategyForClientRole() {
        // Act
        UserStrategy strategy = userMapperStrategyFactory.getStrategy(UserRole.ROLE_CLIENT);

        // Assert
        assertThat(strategy).isEqualTo(clientStrategy); // Vérifie que la stratégie retournée est correcte
        verify(clientStrategy, times(1)).supports(UserRole.ROLE_CLIENT); // Vérifie que la méthode `supports` a été appelée
    }

    /**
     * Test pour vérifier que la stratégie correcte est retournée pour le rôle INTERNAL_USER.
     */
    @Test
    void getStrategy_shouldReturnInternalUserStrategyForInternalUserRole() {
        // Act
        UserStrategy strategy = userMapperStrategyFactory.getStrategy(UserRole.ROLE_INTERNAL_USER);

        // Assert
        assertThat(strategy).isEqualTo(internalUserStrategy); // Vérifie que la stratégie retournée est correcte
        verify(internalUserStrategy, times(1)).supports(UserRole.ROLE_INTERNAL_USER); // Vérifie que la méthode `supports` a été appelée
    }

    /**
     * Test pour vérifier qu'une exception est levée si aucun rôle ne correspond.
     */
    @Test
    void getStrategy_shouldThrowExceptionForUnsupportedRole() {
        // Arrange
        UserRole unsupportedRole = UserRole.ROLE_PARTNER; // Rôle non supporté

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
                userMapperStrategyFactory.getStrategy(unsupportedRole)
        );

        assertThat(exception.getMessage()).isEqualTo("No strategy found for role: ROLE_PARTNER");
    }
}