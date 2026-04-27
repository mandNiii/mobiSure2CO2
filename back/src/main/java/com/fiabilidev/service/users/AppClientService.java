package com.fiabilidev.service.users;

import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.dto.users.AppClientDTO;

public interface AppClientService {

    AppClient updateByAdmin(AppClient existingClient, AppClientDTO updatedData);

}
