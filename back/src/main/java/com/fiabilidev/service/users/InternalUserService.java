package com.fiabilidev.service.users;


import com.fiabilidev.domain.users.AppInternalUser;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.dto.users.AppInternalUserDTO;
import com.fiabilidev.dto.users.AppUserDTO;

import java.util.List;

public interface InternalUserService {

    List<AppClientDTO> getAllClients();

    AppUserDTO updateUser(Long userId, AppUserDTO updatedData);

    AppInternalUser updateByAdmin(AppInternalUser existingUser, AppInternalUserDTO updatedData);

}
