package com.fiabilidev.service.users;


import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import org.springframework.stereotype.Component;

/**
 * Strategy interface for AppUser entities.
 */
@Component
public interface UserStrategy {

    AppUserDTO toDTO(AppUser user, DtoMapper dtoMapper);

    AppUser updateByAdmin(AppUser existingUser, AppUserDTO updatedData);

    AppUser updateByInternalUser(AppUser existingUser, AppUserDTO updatedData);

    boolean supports(UserRole role);

}
