package com.fiabilidev.impl.users;

import java.util.Map;

import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.dto.users.AppUserDTO;
import com.fiabilidev.service.users.UserMapperStrategyFactory;
import com.fiabilidev.service.users.UserStrategy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppClientRegistrationDTO;
import com.fiabilidev.mapper.DtoMapper;
import com.fiabilidev.record.LoginRequest;
import com.fiabilidev.repository.users.AppUserRepository;
import com.fiabilidev.service.users.AppUserService;
import com.fiabilidev.utils.TokenUtil;

@Service
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepository appUserRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    private final UserMapperStrategyFactory userMapperStrategyFactory;

    private final DtoMapper dtoMapper;

    public AppUserServiceImpl(AppUserRepository appUserRepository, BCryptPasswordEncoder bCryptPasswordEncoder,
                              UserMapperStrategyFactory userMapperStrategyFactory, DtoMapper dtoMapper) {
        this.appUserRepository = appUserRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userMapperStrategyFactory = userMapperStrategyFactory;
        this.dtoMapper = dtoMapper;
    }

    /**
     * Registers a new user in the application.
     * @param appClientRegistrationDTO the dto containing user registration details
     * @return  the registered user details
     */
    @Override
    public AppClientDTO registerUser(AppClientRegistrationDTO appClientRegistrationDTO) {
        if (appUserRepository.existsAppUserByLogin(appClientRegistrationDTO.getLogin())) {
            throw new IllegalArgumentException("Ce login est déjà utilisé");
        }
        if (appUserRepository.existsAppUserByEmail(appClientRegistrationDTO.getEmail())) {
            throw new IllegalArgumentException("Cet email est déjà utilisé");
        }
        String hashedPassword = bCryptPasswordEncoder.encode(appClientRegistrationDTO.getPassword());
        AppClient newClient = new AppClient(appClientRegistrationDTO.getLogin(), hashedPassword,
                appClientRegistrationDTO.getFirstName(), appClientRegistrationDTO.getLastName(),
                appClientRegistrationDTO.getEmail(), appClientRegistrationDTO.getPhoneNumber(),
                UserRole.ROLE_CLIENT, appClientRegistrationDTO.getAddress());
        AppClient registerClient = appUserRepository.save(newClient);
        return dtoMapper.toAppClientDTO(registerClient);
    }

    @Override
    public Map<String, Object> login(LoginRequest loginRequest) {
        AppUser user = appUserRepository.findAppUserByEmail(loginRequest.email());
        if (user == null || !bCryptPasswordEncoder.matches(loginRequest.password(), user.getPassword())) {
            throw new IllegalArgumentException("Email ou mot de passe incorrect");
        }
        String token = TokenUtil.generateToken(user.getEmail(), user.getRole().toString());
        UserStrategy userStrategy = userMapperStrategyFactory.getStrategy(user.getRole());
        AppUserDTO userDTO = userStrategy.toDTO(user, dtoMapper);
        return Map.of( "user", userDTO, "token", token);
    }

    @Override
    public String changePassword(Long userId, String newPassword) {
        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
        String hashedPassword = bCryptPasswordEncoder.encode(newPassword);
        user.setPassword(hashedPassword);
        user.setHasToChangePassword(false);
        AppUser savedUser = appUserRepository.save(user);
        // we return the role to the front server to redirect the user to the right page
        return savedUser.getRole().toString();
    }

    @Override
    public AppUser findById(Long userId) {
        return appUserRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
    }

}
