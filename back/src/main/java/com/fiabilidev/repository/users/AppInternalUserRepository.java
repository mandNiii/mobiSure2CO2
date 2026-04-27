package com.fiabilidev.repository.users;

import com.fiabilidev.domain.users.AppInternalUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppInternalUserRepository extends JpaRepository<AppInternalUser, Long> {}
