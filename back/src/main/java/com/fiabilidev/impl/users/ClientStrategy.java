package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.service.users.UserStrategy;
import com.fiabilidev.service.users.AppClientService;
import org.springframework.stereotype.Component;


@Component
public class ClientStrategy implements UserStrategy {

    private final AppClientService appClientService;

    public ClientStrategy(AppClientService appClientService) {
        this.appClientService = appClientService;
    }

    @Override
    public AppClientDTO toDTO(AppUser user, DtoMapper dtoMapper) {
        return dtoMapper.toAppClientDTO((AppClient)user);
    }

    @Override
    public AppUser updateByAdmin(AppUser existingUser, AppUserDTO updatedData) {
        return appClientService.updateByAdmin((AppClient) existingUser, (AppClientDTO) updatedData);
    }

    @Override
    public AppUser updateByInternalUser(AppUser existingUser, AppUserDTO updatedData) {
        // For now, admins and internal users update clients in the same way
        return updateByAdmin(existingUser, updatedData);
    }

    @Override
    public boolean supports(UserRole role) {
        return role == UserRole.ROLE_CLIENT;
    }

}
