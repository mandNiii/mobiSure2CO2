package com.fiabilidev.repository.contracts;

import com.fiabilidev.domain.contracts.Contract;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContractRepository extends JpaRepository<Contract, Long> {

    List<Contract> findByClientId(Long clientId);

    boolean existsByReferenceNumber(String referenceNumber);

    Optional<Contract> findByReferenceNumber(String referenceNumber);

}
