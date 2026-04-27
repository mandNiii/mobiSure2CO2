package com.fiabilidev.repository.users;

import com.fiabilidev.domain.users.AppClient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppClientRepository extends JpaRepository<AppClient, Long> {

    Optional<AppClient> findAppClientsByEmail(String email);
}
