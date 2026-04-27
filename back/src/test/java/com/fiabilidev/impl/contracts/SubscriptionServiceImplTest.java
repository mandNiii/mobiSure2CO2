package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.*;
import com.fiabilidev.domain.contracts.enums.ContractOptionStatus;
import com.fiabilidev.domain.contracts.enums.ContractStatus;
import com.fiabilidev.domain.transportations.TransportationType;
import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.InsuredPerson;
import com.fiabilidev.dto.contracts.SubscriptionDTO;
import com.fiabilidev.dto.users.InsuredPersonDTO;
import com.fiabilidev.repository.contracts.*;
import com.fiabilidev.repository.users.AppClientRepository;
import com.fiabilidev.repository.users.InsuredPersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class SubscriptionServiceImplTest {

    @Mock
    private ContractRepository contractRepository;

    @Mock
    private ContractTemplateRepository contractTemplateRepository;

    @Mock
    private CoverageRepository coverageRepository;

    @Mock
    private AvailableOptionRepository availableOptionRepository;

    @Mock
    private InsuredPersonRepository insuredPersonRepository;

    @Mock
    private ContractOptionRepository contractOptionRepository;

    @Mock
    private AppClientRepository appClientRepository;

    @InjectMocks
    private SubscriptionServiceImpl subscriptionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    /**
     * Test pour vérifier la méthode calculateFinalPrice.
     */
    @Test
    void calculateFinalPrice_shouldReturnCorrectPrice() {
        // Arrange
        SubscriptionDTO subscriptionDTO = new SubscriptionDTO();
        subscriptionDTO.setContractType(1L);
        subscriptionDTO.setCoverageType("Full Coverage");
        subscriptionDTO.setStartDate(LocalDate.now());
        subscriptionDTO.setEndDate(LocalDate.now().plusDays(365));
        subscriptionDTO.setOptions(Collections.singletonList(1L));

        // Initialisation de l'objet InsuredPersonDTO avec les setters
        InsuredPersonDTO insuredPersonDTO = new InsuredPersonDTO();
        insuredPersonDTO.setFirstName("John");
        insuredPersonDTO.setLastName("Doe");
        insuredPersonDTO.setEmail("john.doe@example.com");
        insuredPersonDTO.setPhoneNumber("123456789");
        insuredPersonDTO.setMainInsured(true);

        subscriptionDTO.setInsuredPersons(Collections.singletonList(insuredPersonDTO));
        subscriptionDTO.setYearsOfDriving("10");
        subscriptionDTO.setDeductible(500.0);

        ContractTemplate contractTemplate = new ContractTemplate();
        contractTemplate.setBasePrice(1000.0);
        contractTemplate.setBaseCo2Emissions(50.0);
        contractTemplate.setDefaultDeductible(1000.0);

        Coverage coverage = new Coverage();
        coverage.setPrice(200.0);

        AvailableOption availableOption = new AvailableOption();
        availableOption.setBasePrice(100.0);

        when(contractTemplateRepository.findById(subscriptionDTO.getContractType())).thenReturn(Optional.of(contractTemplate));
        when(coverageRepository.findByNameAndContractTemplateId(subscriptionDTO.getCoverageType(), contractTemplate.getId())).thenReturn(Optional.of(coverage));
        when(availableOptionRepository.findById(1L)).thenReturn(Optional.of(availableOption));

        // Act
        Double finalPrice = subscriptionService.calculateFinalPrice(subscriptionDTO);

        // Assert
        assertThat(finalPrice).isNotNull();
        assertThat(finalPrice).isGreaterThan(0.0);
    }

    /**
     * Test pour vérifier que la méthode calculateFinalPrice lève une exception si le type de contrat est introuvable.
     */
    @Test
    void calculateFinalPrice_shouldThrowExceptionWhenContractTypeNotFound() {
        // Arrange
        SubscriptionDTO subscriptionDTO = new SubscriptionDTO();
        subscriptionDTO.setContractType(1L);

        when(contractTemplateRepository.findById(subscriptionDTO.getContractType())).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> subscriptionService.calculateFinalPrice(subscriptionDTO));
    }
}