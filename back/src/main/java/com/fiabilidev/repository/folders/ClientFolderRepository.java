package com.fiabilidev.repository.folders;

import com.fiabilidev.domain.folders.ClientFolder;
import com.fiabilidev.domain.users.AppClient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientFolderRepository extends JpaRepository<ClientFolder, Long> {
    Optional<ClientFolder> findByClient(AppClient client);
}
