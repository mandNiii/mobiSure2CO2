package com.fiabilidev.controller.contracts;

import com.fiabilidev.dto.contracts.SubscriptionDTO;
import com.fiabilidev.service.contracts.SubscriptionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

public class SubscriptionControllerTest {

    @Mock
    private SubscriptionService subscriptionService;

    @InjectMocks
    private SubscriptionController subscriptionController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSubscribe() {
        // Arrange
        SubscriptionDTO subscriptionDTO = new SubscriptionDTO();

        // Act
        subscriptionController.subscribe(subscriptionDTO);

        // Assert
        verify(subscriptionService, times(1)).subscribe(subscriptionDTO);
    }
}