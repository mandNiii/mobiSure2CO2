package com.fiabilidev.impl.users;


import com.fiabilidev.domain.users.AppClient;
import com.fiabilidev.dto.users.AppClientDTO;
import com.fiabilidev.service.users.AppClientService;
import org.springframework.stereotype.Service;

@Service
public class AppClientServiceImpl implements AppClientService {

    @Override
    public AppClient updateByAdmin(AppClient existingClient, AppClientDTO updatedData) {
        existingClient.setFirstName(updatedData.getFirstName());
        existingClient.setLastName(updatedData.getLastName());
        existingClient.setEmail(updatedData.getEmail());
        existingClient.setPhoneNumber(updatedData.getPhoneNumber());
        existingClient.setAddress(updatedData.getAddress());
        return existingClient;
    }

}
