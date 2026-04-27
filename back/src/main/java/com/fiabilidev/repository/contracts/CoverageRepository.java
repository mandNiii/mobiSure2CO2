package com.fiabilidev.repository.contracts;

import com.fiabilidev.domain.contracts.Coverage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CoverageRepository extends JpaRepository<Coverage, Long> {

    Optional<Coverage> findByNameAndContractTemplateId(String name, Long templateId);

}
