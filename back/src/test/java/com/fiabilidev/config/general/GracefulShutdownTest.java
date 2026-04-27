package com.fiabilidev.config.general;

import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.context.event.ContextClosedEvent;

import static org.mockito.Mockito.*;

class GracefulShutdownTest {

    @Mock
    private HikariDataSource dataSource;

    private GracefulShutdown gracefulShutdown;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        gracefulShutdown = new GracefulShutdown(dataSource);
    }

    /**
     * Test pour vérifier que la méthode `onApplicationEvent` ferme le dataSource si celui-ci n'est pas null.
     */
    @Test
    void onApplicationEvent_shouldCloseDataSourceWhenNotNull() {
        // Arrange
        ContextClosedEvent event = mock(ContextClosedEvent.class);

        // Act
        gracefulShutdown.onApplicationEvent(event);

        // Assert
        verify(dataSource, times(1)).close(); // Vérifie que la méthode `close` est appelée une fois
    }

    /**
     * Test pour vérifier que la méthode `onApplicationEvent` ne fait rien si le dataSource est null.
     */
    @Test
    void onApplicationEvent_shouldDoNothingWhenDataSourceIsNull() {
        // Arrange
        gracefulShutdown = new GracefulShutdown(null); // DataSource null
        ContextClosedEvent event = mock(ContextClosedEvent.class);

        // Act
        gracefulShutdown.onApplicationEvent(event);

        // Assert
        // Vérifie que la méthode `close` n'est jamais appelée
        verify(dataSource, never()).close();
    }
}