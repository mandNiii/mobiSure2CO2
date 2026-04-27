package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.service.users.InternalUserService;
import com.fiabilidev.service.users.UserMapperStrategyFactory;
import com.fiabilidev.service.users.UserStrategy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternalUserServiceImpl implements InternalUserService {

    private final DtoMapper dtoMapper;
    private final AppUserRepository appUserRepository;

    private final UserMapperStrategyFactory userMapperStrategyFactory;

    public InternalUserServiceImpl(DtoMapper dtoMapper, AppUserRepository appUserRepository,
                                   @Lazy UserMapperStrategyFactory userMapperStrategyFactory) {
        this.appUserRepository = appUserRepository;
        this.dtoMapper = dtoMapper;
        this.userMapperStrategyFactory = userMapperStrategyFactory;
    }

    /**
     * Get all clients from the database and map them to DTOs.
     *
     * @return a list of AppClientDTO
     */
    @Override
    public List<AppClientDTO> getAllClients() {
        return appUserRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == UserRole.ROLE_CLIENT)
                .map(user -> dtoMapper.toAppClientDTO((AppClient) user))
                .toList();
    }

    @Override
    public AppUserDTO updateUser(Long userId, AppUserDTO updatedData) {
        AppUser existingUser = appUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));

        if (!userId.equals(updatedData.getId())) {
            throw new IllegalArgumentException("L'identifiant de l'utilisateur ne correspond pas");
        }

        UserStrategy strategy = userMapperStrategyFactory.getStrategy(existingUser.getRole());
        AppUser updatedUser = strategy.updateByInternalUser(existingUser, updatedData);
        AppUser savedUser = appUserRepository.save(updatedUser);
        return strategy.toDTO(savedUser, dtoMapper);
    }

    @Override
    public AppInternalUser updateByAdmin(AppInternalUser existingUser, AppInternalUserDTO updatedData) {
        existingUser.setFirstName(updatedData.getFirstName());
        existingUser.setLastName(updatedData.getLastName());
        existingUser.setEmail(updatedData.getEmail());
        existingUser.setPhoneNumber(updatedData.getPhoneNumber());
        existingUser.setAddress(updatedData.getAddress());
        return existingUser;
    }

}