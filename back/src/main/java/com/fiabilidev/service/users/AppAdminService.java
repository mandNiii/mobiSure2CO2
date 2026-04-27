package com.fiabilidev.service.users;


import com.fiabilidev.dto.users.AppInternalUserRegistrationDTO;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;

import java.util.List;

public interface AppAdminService {

    AppInternalUserDTO registerAppInternalUser(AppInternalUserRegistrationDTO appInternalUserRegistrationDTO);

    List<AppInternalUserDTO> getAllInternalUsers();

    AppInternalUserDTO getInternalUserById(Long id);

    List<AppUserDTO> getAllUsers();

    AppUserDTO updateUser(Long userId, AppUserDTO updatedData);

    void resetPassword(Long userId);

    void deleteUser(Long userId);

    AppInternalUserDTO createInternalUser(AppInternalUserRegistrationDTO appInternalUserRegistrationDTO);

}
