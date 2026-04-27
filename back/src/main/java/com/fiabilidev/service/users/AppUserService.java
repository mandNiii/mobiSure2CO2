package com.fiabilidev.service.users;

import java.util.Map;

import com.fiabilidev.domain.users.AppUser;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppClientRegistrationDTO;
import com.fiabilidev.record.LoginRequest;

public interface AppUserService {

    AppClientDTO registerUser(AppClientRegistrationDTO appClientRegistrationDTO);

    Map<String, Object> login(LoginRequest loginRequest);

    String changePassword(Long userId, String newPassword);

    AppUser findById(Long userId);

}
