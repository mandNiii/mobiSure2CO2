package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.AvailableOption;
import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.contracts.ContractOption;
import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.domain.contracts.Coverage;
import com.fiabilidev.domain.contracts.enums.ContractOptionStatus;
import com.fiabilidev.domain.contracts.enums.ContractStatus;
import com.fiabilidev.domain.transportations.TransportationType;
import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.InsuredPerson;
import com.fiabilidev.dto.contracts.SubscriptionDTO;
import com.fiabilidev.dto.users.InsuredPersonDTO;
import com.fiabilidev.repository.contracts.AvailableOptionRepository;
import com.fiabilidev.repository.contracts.ContractOptionRepository;
import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import com.fiabilidev.repository.contracts.CoverageRepository;
import com.fiabilidev.repository.users.AppClientRepository;
import com.fiabilidev.repository.contracts.ContractRepository;
import com.fiabilidev.repository.users.InsuredPersonRepository;
import com.fiabilidev.service.contracts.SubscriptionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    private final ContractRepository contractRepository;
    private final ContractTemplateRepository contractTemplateRepository;
    private final CoverageRepository coverageRepository;
    private final AvailableOptionRepository availableOptionRepository;
    private final InsuredPersonRepository insuredPersonRepository;
    private final ContractOptionRepository contractOptionRepository;
    private final AppClientRepository appClientRepository;
    private static final double CO2_PRICE_PER_KG = 0.5;

    public SubscriptionServiceImpl(ContractRepository contractRepository,
                                   ContractTemplateRepository contractTemplateRepository,
                                   CoverageRepository coverageRepository,
                                   AvailableOptionRepository availableOptionRepository,
                                   InsuredPersonRepository insuredPersonRepository,
                                   ContractOptionRepository contractOptionRepository,
                                   AppClientRepository appClientRepository) {
        this.contractRepository = contractRepository;
        this.contractTemplateRepository = contractTemplateRepository;
        this.coverageRepository = coverageRepository;
        this.availableOptionRepository = availableOptionRepository;
        this.insuredPersonRepository = insuredPersonRepository;
        this.contractOptionRepository = contractOptionRepository;
        this.appClientRepository = appClientRepository;
    }

    @Override
    @Transactional
    public void subscribe(SubscriptionDTO subscriptionDTO) {
        ContractTemplate contractTemplate = contractTemplateRepository.findById(subscriptionDTO.getContractType())
                .orElseThrow(() -> new IllegalArgumentException("Contract type not found"));
        Coverage coverage = coverageRepository.findByNameAndContractTemplateId(subscriptionDTO.getCoverageType(),
                        contractTemplate.getId())
                .orElseThrow(() -> new IllegalArgumentException("Coverage type not found"));

        InsuredPersonDTO mainInsuredDto = subscriptionDTO.getInsuredPersons().stream()
                .filter(InsuredPersonDTO::isMainInsured)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Main insured person not found"));

        AppClient mainClient =  appClientRepository.findAppClientsByEmail(mainInsuredDto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Main client not found"));
        double vehicleSpecificCo2Emmissions = subscriptionDTO.getVehicleSpecificCo2Amount() != null ?
                subscriptionDTO.getVehicleSpecificCo2Amount() : contractTemplate.getBaseCo2Emissions();

        Contract contract = new Contract();
        contract.setTemplate(contractTemplate);
        contract.setCoverage(coverage);
        contract.setSubscriptionDate(LocalDate.now());
        TransportationType.getTransportationTypeFromDescription(subscriptionDTO.getTransportationType())
                .ifPresent(contract::setTransportationType);
        contract.setStartDate(subscriptionDTO.getStartDate());
        contract.setExpirationDate(subscriptionDTO.getEndDate());
        contract.setStatus(ContractStatus.ACTIVE);
        contract.setCarbonOffsetting(subscriptionDTO.isCarbonOffsetting());
        contract.setAmount(contractTemplate.getBasePrice());
        contract.setCo2Emissions(vehicleSpecificCo2Emmissions);
        contract.setClient(mainClient);

        // Generate a unique reference number
        String ref;
        do {
            ref = generateUniqueReferenceNumber();
        } while (contractRepository.existsByReferenceNumber(ref));

        contract.setReferenceNumber(ref);

        double finalPrice = calculateFinalPrice(subscriptionDTO);

        contract.setAmount(finalPrice);

        contractRepository.save(contract);

        mainClient.addContract(contract);

        Set<ContractOption> contractOptions = subscriptionDTO.getOptions().stream()
                .map(optionId -> availableOptionRepository.findById(optionId)
                        .orElseThrow(() -> new IllegalArgumentException("Available option not found")))
                .map(availableOption -> {
                    ContractOption option = new ContractOption();
                    option.setName(availableOption.getName());
                    option.setDescription(availableOption.getDescription());
                    option.setBasePrice(availableOption.getBasePrice());
                    option.setAdditionalCo2Emissions(option.getAdditionalCo2Emissions());
                    option.setActivationDate(LocalDateTime.now());
                    option.setStatus(ContractOptionStatus.ACTIVE);
                    option.setContract(contract);
                    return option;
                })
                .collect(Collectors.toSet());

        contractOptionRepository.saveAll(contractOptions);
        contract.setOptions(contractOptions);

        Set<InsuredPerson> insuredPersons = subscriptionDTO.getInsuredPersons().stream()
                .filter(p -> !p.isMainInsured())
                .map(dto -> new InsuredPerson(
                        dto.getFirstName(),
                        dto.getLastName(),
                        dto.getEmail(),
                        dto.getPhoneNumber(),
                        false,
                        contract
                ))
                .collect(Collectors.toSet());

        insuredPersonRepository.saveAll(insuredPersons);
        contract.setInsuredPersons(insuredPersons);

        // final contract save
        contractRepository.save(contract);
        System.out.println("The contract has been created successfully");
    }

    private String generateUniqueReferenceNumber() {
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String uuidPart = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return "CONTRAT-" + datePart + "-" + uuidPart;
    }

    @Override
    public Double calculateFinalPrice(SubscriptionDTO dto) {
        ContractTemplate template = contractTemplateRepository.findById(dto.getContractType())
                .orElseThrow(() -> new IllegalArgumentException("Contract type not found"));

        Coverage coverage = coverageRepository.findByNameAndContractTemplateId(dto.getCoverageType(), template.getId())
                .orElseThrow(() -> new IllegalArgumentException("Coverage type not found"));

        double basePrice = template.getBasePrice();
        double coveragePrice = coverage.getPrice();

        double optionsPrice = dto.getOptions().stream()
                .map(optionId -> availableOptionRepository.findById(optionId)
                        .orElseThrow(() -> new IllegalArgumentException("Option not found")))
                .mapToDouble(AvailableOption::getBasePrice)
                .sum();

        // Duration multiplier
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(dto.getStartDate(), dto.getEndDate());
        double durationMultiplier = daysBetween / 365.0;

        // Number of insured persons
        int numberOfInsured = dto.getInsuredPersons().size();

        // Driving experience factor
        double yearsOfDriving = 0;
        try {
            yearsOfDriving = Double.parseDouble(dto.getYearsOfDriving());
        } catch (NumberFormatException | NullPointerException e) {
            yearsOfDriving = 0;
        }
        double drivingExperienceFactor = 1.0;
        if (yearsOfDriving >= 5 && yearsOfDriving < 10) {
            drivingExperienceFactor = 0.95;
        } else if (yearsOfDriving >= 10) {
            drivingExperienceFactor = 0.90;
        }

        // Deductible factor
        double deductible = dto.getDeductible() != null ? dto.getDeductible() : template.getDefaultDeductible();
        double deductibleFactor = 1.0;
        if (deductible > template.getDefaultDeductible()) {
            deductibleFactor = 0.95;
        } else if (deductible < template.getDefaultDeductible()) {
            deductibleFactor = 1.10;
        }

        // Vehicle specific co2 emissions (in kg)
        double co2Emissions = dto.getVehicleSpecificCo2Amount() != null ? dto.getVehicleSpecificCo2Amount()
                : template.getBaseCo2Emissions();
        // could move this to a separate method/class
        double co2Price = co2Emissions * CO2_PRICE_PER_KG;

        // Final price calculation
        double finalAmount = (basePrice + coveragePrice + optionsPrice + co2Price)
                * durationMultiplier
                * numberOfInsured
                * drivingExperienceFactor
                * deductibleFactor;

        return Math.round(finalAmount * 100.0) / 100.0;
    }
}
