package com.fiabilidev.impl.contracts;

import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

class InMemoryTemplateInitializerTest {

    @Mock
    private ContractTemplateRepository contractTemplateRepository;

    @InjectMocks
    private InMemoryTemplateInitializer inMemoryTemplateInitializer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test de la méthode init().
     * Vérifie que les templates sont correctement initialisés lorsque la base est vide.
     */
    @Test
    void init_shouldInitializeTemplatesWhenDatabaseIsEmpty() {
        // Arrange
        when(contractTemplateRepository.count()).thenReturn(0L);

        // Act
        inMemoryTemplateInitializer.init();

        // Assert
        verify(contractTemplateRepository, times(1)).count();
        verify(contractTemplateRepository, atLeastOnce()).save(any());
    }

    /**
     * Test de la méthode init().
     * Vérifie que l'initialisation est ignorée si des templates existent déjà.
     */
    @Test
    void init_shouldNotInitializeTemplatesWhenDatabaseIsNotEmpty() {
        // Arrange
        when(contractTemplateRepository.count()).thenReturn(5L);

        // Act
        inMemoryTemplateInitializer.init();

        // Assert
        verify(contractTemplateRepository, times(1)).count();
        verify(contractTemplateRepository, never()).save(any());
    }
}