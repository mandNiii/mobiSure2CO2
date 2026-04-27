package com.fiabilidev.repository.contracts;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fiabilidev.domain.contracts.AssistanceFile;

public interface AssistanceFileRepository extends JpaRepository<AssistanceFile, Long> {
}
