package com.fiabilidev.impl.contracts;

import com.fiabilidev.domain.contracts.AvailableOption;
import com.fiabilidev.domain.contracts.ContractTemplate;
import com.fiabilidev.domain.contracts.Coverage;
import com.fiabilidev.domain.transportations.TransportationType;
import com.fiabilidev.repository.contracts.ContractTemplateRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class InMemoryTemplateInitializer {

    private final ContractTemplateRepository contractTemplateRepository;

    public InMemoryTemplateInitializer(ContractTemplateRepository contractTemplateRepository) {
        this.contractTemplateRepository = contractTemplateRepository;
    }

    @PostConstruct
    public void init() {
        if (contractTemplateRepository.count() == 0) {
            initAutomobileTemplate();
            initMotoTemplate();
            initVeloTemplate();
            initTrottinetteTemplate();
            initTrainTemplate();
            initAvionTemplate();
            System.out.println("InMemoryTemplateInitializer > La base de données a été initialisée avec les templates.");
        } else {
            System.out.println("InMemoryTemplateInitializer > La base de données contient déjà des templates, initialisation ignorée.");
        }
    }

    private void initAutomobileTemplate() {
        ContractTemplate auto = new ContractTemplate("Voiture",
                "Formule Standard pour voiture particulière", 300.0, 25.0,
                TransportationType.CAR, 500.0, true);

        Set<Coverage> coverages = Set.of(
                new Coverage("Responsabilité Civile", "Couverture de la responsabilité civile", 0.0, auto),
                new Coverage("Tous Risques", "Couverture tous risques", 120.0, auto),
                new Coverage("Intermédiaire (ou Tiers +)", "Couverture intermédiaire", 70.0, auto),
                new Coverage("Vol et Incendie", "Protection contre le vol et incendie", 60.0, auto),
                new Coverage("Bris de Glace", "Couverture pour les bris de glace", 30.0, auto),
                new Coverage("Dommages Collision", "Couverture des dommages en cas de collision", 50.0, auto),
                new Coverage("Dommages Tous Accidents", "Couverture pour tous types d’accidents", 100.0, auto),
                new Coverage("Assistance", "Assistance en cas de panne ou d’accident", 20.0, auto)
        );
        auto.setCoverages(coverages);

        Set<AvailableOption> options = Set.of(
                new AvailableOption("Protection Conducteur",
                        "Indemnisation en cas de blessures du conducteur", 30.0,
                        2.0, "Couvre les dommages corporels du conducteur", auto),
                new AvailableOption("Panne Mécanique", "Couvre les pannes mécaniques majeures",
                        20.0, 1.0, "Dépannage et réparation mécanique", auto),
                new AvailableOption("Catastrophes Naturelles", "Garantit les dommages suite à inondation," +
                        " tempête, grêle", 15.0, 1.0,
                        "Protection contre les catastrophes naturelles", auto)
        );
        auto.setAvailableOptions(options);

        contractTemplateRepository.save(auto);
    }

    private void initMotoTemplate() {
        ContractTemplate moto = new ContractTemplate("Moto",
                "Formule Standard pour moto ou scooter", 200.0, 15.0,
                TransportationType.MOTORBIKE, 400.0, true);

        Set<Coverage> coverages = Set.of(
                new Coverage("Responsabilité Civile", "Couverture de la responsabilité civile", 0.0, moto),
                new Coverage("Intermédiaire (ou Tiers +)", "Couverture intermédiaire", 50.0, moto),
                new Coverage("Vol et Incendie", "Protection contre le vol et incendie", 40.0, moto),
                new Coverage("Assistance", "Assistance en cas de panne ou d’accident", 15.0, moto)
        );
        moto.setCoverages(coverages);

        Set<AvailableOption> options = Set.of(
                new AvailableOption("Protection Conducteur Moto",
                        "Indemnisation en cas de chute du conducteur", 25.0, 1.0,
                        "Protection contre les accidents du conducteur", moto)
        );
        moto.setAvailableOptions(options);

        contractTemplateRepository.save(moto);
    }

    private void initVeloTemplate() {
        ContractTemplate velo = new ContractTemplate("Vélo", "Protection basique pour vélo",
                80.0, 0.0, TransportationType.BIKE, 100.0, true);

        Set<Coverage> coverages = Set.of(
                new Coverage("Responsabilité Civile", "Couverture de la responsabilité civile", 0.0, velo),
                new Coverage("Vol et Incendie", "Protection contre le vol et incendie", 20.0, velo)
        );
        velo.setCoverages(coverages);

        Set<AvailableOption> options = Set.of(
                new AvailableOption("Vol Vélo", "Remboursement en cas de vol sous conditions d'antivol",
                        15.0, 0.0, "Garantie contre le vol du vélo", velo)
        );
        velo.setAvailableOptions(options);

        contractTemplateRepository.save(velo);
    }

    private void initTrainTemplate() {
        ContractTemplate train = new ContractTemplate("Train",
                "Couverture pour trajets en train", 60.0, 5.0,
                TransportationType.TRAIN, 80.0, true);

        Set<Coverage> coverages = Set.of(
                new Coverage("Assurance Bagages", "Protection des bagages en cas de vol ou perte", 10.0, train)
        );
        train.setCoverages(coverages);

        Set<AvailableOption> options = Set.of(
                new AvailableOption("Assurance Bagages", "Protège les bagages en cas de perte ou vol",
                        10.0, 0.0, "Protection des bagages pendant le trajet", train)
        );
        train.setAvailableOptions(options);

        contractTemplateRepository.save(train);
    }

    private void initTrottinetteTemplate() {
        ContractTemplate trottinette = new ContractTemplate("Trottinette", "Formule pour trottinettes électriques",
                100.0, 2.0, TransportationType.BIKE, 150.0, true);

        Set<Coverage> coverages = Set.of(
                new Coverage("Responsabilité Civile", "Couverture de la responsabilité civile", 0.0, trottinette),
                new Coverage("Vol et Incendie", "Protection contre le vol et incendie", 25.0, trottinette)
        );
        trottinette.setCoverages(coverages);

        Set<AvailableOption> options = Set.of(
                new AvailableOption("Protection Conducteur Trottinette",
                        "Protection en cas de chute du conducteur", 20.0, 0.5,
                        "Couvre les blessures du conducteur", trottinette)
        );
        trottinette.setAvailableOptions(options);

        contractTemplateRepository.save(trottinette);
    }

    private void initAvionTemplate() {
        ContractTemplate avion = new ContractTemplate("Avion",
                "Formule pour déplacements aériens", 400.0, 80.0,
                TransportationType.PLANE, 600.0, true);

        Set<Coverage> coverages = Set.of(
                new Coverage("Assurance Bagages", "Protection des bagages contre perte ou dommage", 20.0, avion),
                new Coverage("Annulation Vol", "Remboursement en cas d'annulation", 25.0, avion)
        );
        avion.setCoverages(coverages);

        Set<AvailableOption> options = Set.of(
                new AvailableOption("Annulation Vol", "Remboursement partiel si annulation",
                        30.0, 0.0, "Couverture en cas d'annulation de vol", avion),
                new AvailableOption("Assurance Bagages Avion",
                        "Protège les bagages contre perte ou dommage en avion", 20.0,
                        1.0, "Assurance pour les bagages en avion", avion)
        );

        avion.setAvailableOptions(options);

        contractTemplateRepository.save(avion);
    }
}