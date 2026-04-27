package com.fiabilidev.repository.contracts;

import com.fiabilidev.domain.contracts.Assistance;
import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssistanceRepository extends JpaRepository<Assistance, Long> {

    List<Assistance> findByStatus(AssistanceStatus status);

    boolean existsByAssistanceReferenceNumber(String referenceNumber);

    Optional<Assistance> findByAssistanceReferenceNumber(String referenceNumber);
}
