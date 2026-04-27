package com.fiabilidev.repository.users;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    AppUser findAppUserByEmail(String email);

    boolean existsAppUserByLogin(String login);

    boolean existsAppUserByEmail(String email);

    List<AppUser> findAllByRole(UserRole role);

}
