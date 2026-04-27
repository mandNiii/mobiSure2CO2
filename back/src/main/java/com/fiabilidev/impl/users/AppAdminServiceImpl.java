package com.fiabilidev.impl.users;

import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppInternalUserRegistrationDTO;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.service.users.AppAdminService;
import com.fiabilidev.service.users.UserMapperStrategyFactory;
import com.fiabilidev.service.users.UserStrategy;
import com.fiabilidev.utils.GenerateTempPasswordUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppAdminServiceImpl implements AppAdminService {

    private final AppUserRepository appUserRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final DtoMapper dtoMapper;

    private final UserMapperStrategyFactory userMapperStrategyFactory;

    public AppAdminServiceImpl(AppUserRepository appUserRepository, BCryptPasswordEncoder bCryptPasswordEncoder,
                               DtoMapper dtoMapper, UserMapperStrategyFactory userMapperStrategyFactory) {
        this.appUserRepository = appUserRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.dtoMapper = dtoMapper;
        this.userMapperStrategyFactory = userMapperStrategyFactory;
    }

    @Override
    public AppInternalUserDTO registerAppInternalUser(AppInternalUserRegistrationDTO appInternalUserRegistrationDTO) {
        if (appUserRepository.existsAppUserByLogin(appInternalUserRegistrationDTO.getLogin())) {
            throw new IllegalArgumentException("Ce login est déjà utilisé");
        }
        if (appUserRepository.existsAppUserByEmail(appInternalUserRegistrationDTO.getEmail())) {
            throw new IllegalArgumentException("Cet email est déjà utilisé");
        }
        String hashedPassword = bCryptPasswordEncoder.encode(appInternalUserRegistrationDTO.getPassword());
        AppInternalUser appInternalUser = new AppInternalUser(appInternalUserRegistrationDTO.getLogin(), hashedPassword,
                appInternalUserRegistrationDTO.getFirstName(), appInternalUserRegistrationDTO.getLastName(),
                appInternalUserRegistrationDTO.getEmail(), UserRole.ROLE_INTERNAL_USER,
                appInternalUserRegistrationDTO.getPhoneNumber(), appInternalUserRegistrationDTO.getPhoneNumber());
        AppInternalUser registeredInternalUser = appUserRepository.save(appInternalUser);
        return dtoMapper.toAppInternalUserDTO(registeredInternalUser);
    }

    @Override
    public List<AppInternalUserDTO> getAllInternalUsers() {
        return appUserRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == UserRole.ROLE_INTERNAL_USER)
                .map(user -> dtoMapper.toAppInternalUserDTO((AppInternalUser) user))
                .toList();
    }

    @Override
    public AppInternalUserDTO getInternalUserById(Long id) {
        return appUserRepository.findById(id)
                .map(user -> dtoMapper.toAppInternalUserDTO((AppInternalUser) user))
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));
    }

    /**
     * Get all users from the database and map them to DTOs based on their role using the strategy pattern.
     * @return a list of AppUserDTO
     */
    @Override
    public List<AppUserDTO> getAllUsers() {
        List<AppUser> users = appUserRepository.findAll();
        return users.stream()
                .filter(user -> user.getRole() != UserRole.ROLE_ADMIN)
                .map(user -> {
                    var strategy = userMapperStrategyFactory.getStrategy(user.getRole());
                    return strategy.toDTO(user, dtoMapper);
                })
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
        AppUser updatedUser = strategy.updateByAdmin(existingUser, updatedData);
        AppUser savedUser = appUserRepository.save(updatedUser);
        return strategy.toDTO(savedUser, dtoMapper);
    }

    @Override
    public void resetPassword(Long userId) {
        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
        String temporaryPassword = GenerateTempPasswordUtil.generateRandomPassword();
        user.setPassword(bCryptPasswordEncoder.encode(temporaryPassword));
        user.setHasToChangePassword(true);
        appUserRepository.save(user);
    }

    @Override
    public void deleteUser(Long userId) {
        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
        appUserRepository.delete(user);
    }

    @Override
    public AppInternalUserDTO createInternalUser(AppInternalUserRegistrationDTO appInternalUserRegistrationDTO) {
        AppInternalUser newUser = new AppInternalUser(appInternalUserRegistrationDTO.getLogin(),
                bCryptPasswordEncoder.encode(appInternalUserRegistrationDTO.getPassword()),
                appInternalUserRegistrationDTO.getFirstName(), appInternalUserRegistrationDTO.getLastName(),
                appInternalUserRegistrationDTO.getEmail(), UserRole.ROLE_INTERNAL_USER,
                appInternalUserRegistrationDTO.getPhoneNumber(), appInternalUserRegistrationDTO.getPhoneNumber());
        AppInternalUser registeredUser = appUserRepository.save(newUser);
        return dtoMapper.toAppInternalUserDTO(registeredUser);
    }

}
