package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.service.users.InternalUserService;
import com.fiabilidev.service.users.UserMapperStrategyFactory;
import com.fiabilidev.service.users.UserStrategy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class InternalUserStrategy implements UserStrategy {

    private final InternalUserService internalUserService;

    @Lazy
    private final UserMapperStrategyFactory userMapperStrategyFactory;

    public InternalUserStrategy(InternalUserService internalUserService,
                                @Lazy UserMapperStrategyFactory userMapperStrategyFactory) {
        this.internalUserService = internalUserService;
        this.userMapperStrategyFactory = userMapperStrategyFactory;
    }

    @Override
    public AppInternalUserDTO toDTO(AppUser user, DtoMapper dtoMapper) {
        return dtoMapper.toAppInternalUserDTO((AppInternalUser) user);
    }

    @Override
    public AppUser updateByAdmin(AppUser existingUser, AppUserDTO updatedData) {
        return internalUserService.updateByAdmin((AppInternalUser) existingUser, (AppInternalUserDTO) updatedData);
    }

    @Override
    public AppUser updateByInternalUser(AppUser existingUser, AppUserDTO updatedData) {
        throw new UnsupportedOperationException(
                "Internal users cannot update other internal users, only admins can do that");
    }

    @Override
    public boolean supports(UserRole role) {
        return role == UserRole.ROLE_INTERNAL_USER;
    }

}
