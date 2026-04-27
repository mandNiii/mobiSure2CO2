package com.fiabilidev;

import java.time.LocalDate;
import com.fiabilidev.repository.contracts.ContractRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.contracts.enums.ContractStatus;
import com.fiabilidev.domain.contracts.enums.ContractType;
import com.fiabilidev.domain.notifications.Notification;
import com.fiabilidev.domain.users.AppAdmin;
import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.repository.notifications.NotificationRepository;
import com.fiabilidev.repository.users.AppUserRepository;

@SpringBootApplication
@RestController
public class FiabilidevApplication {

    private final AppUserRepository appUserRepository;
    private final NotificationRepository notificationRepository;
    private final ContractRepository contractRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public FiabilidevApplication(AppUserRepository appUserRepository, NotificationRepository notificationRepository,
                                 BCryptPasswordEncoder bCryptPasswordEncoder ,ContractRepository contractRepository) {
        this.appUserRepository = appUserRepository;
        this.notificationRepository = notificationRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.contractRepository = contractRepository;
    }

    @GetMapping("/")
    public String home() {
        return "Spring is here!";
    }

    public static void main(String[] args) {
        SpringApplication.run(FiabilidevApplication.class, args);
    }

    @Bean
    public CommandLineRunner init() {
        String hashedPassword = bCryptPasswordEncoder.encode("a");
        AppInternalUser appInternalUser = new AppInternalUser(
                "Conseiller", hashedPassword, "Julien", "Martin",
                "cons@cons",
                UserRole.ROLE_INTERNAL_USER,
                "12 Rue de la Liberté, 75003 Paris", "+33 1 45 67 89 01");
        AppAdmin appAdmin = new AppAdmin(
                "Admin", hashedPassword, "admin", "admin", "admin@admin",
                UserRole.ROLE_ADMIN, "a", "+6 033 6 06 06 06");
        AppClient appClient = new AppClient(
                "Client", hashedPassword, "Nizar ", "Mandour",
                "cl@cl",
                "+33 1 47 23 56 78", UserRole.ROLE_CLIENT,
                "25 Avenue des Champs-Élysées, 75008 Paris");
        Notification notification = new Notification("test", 1L);

        return args -> {
            try {
                appUserRepository.save(appAdmin);
                appUserRepository.save(appInternalUser);
                AppClient a = appUserRepository.save(appClient);
                appUserRepository.save(a);
                notificationRepository.save(notification);
            } catch (RuntimeException e) {
                System.err.println(e.getMessage());
            }
        };
    }

}
