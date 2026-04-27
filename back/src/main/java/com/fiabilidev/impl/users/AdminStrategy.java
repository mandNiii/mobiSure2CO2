package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppAdmin;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppAdminDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.service.users.UserStrategy;
import org.springframework.stereotype.Component;

@Component
public class AdminStrategy implements UserStrategy {

    @Override
    public AppAdminDTO toDTO(AppUser user, DtoMapper dtoMapper) {
        return dtoMapper.toAppAdminDTO((AppAdmin) user);
    }

    @Override
    public AppUser updateByAdmin(AppUser existingUser, AppUserDTO updatedData) {
        throw new UnsupportedOperationException("There is no update possible for an admin user.");
    }

    @Override
    public AppUser updateByInternalUser(AppUser existingUser, AppUserDTO updatedData) {
        return updateByAdmin(existingUser, updatedData);
    }

    @Override
    public boolean supports(UserRole role) {
        return role == UserRole.ROLE_ADMIN;
    }
}
