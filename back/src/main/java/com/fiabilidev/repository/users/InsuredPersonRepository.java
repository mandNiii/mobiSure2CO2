package com.fiabilidev.repository.users;

import com.fiabilidev.domain.users.InsuredPerson;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuredPersonRepository extends JpaRepository<InsuredPerson, Long> {}
