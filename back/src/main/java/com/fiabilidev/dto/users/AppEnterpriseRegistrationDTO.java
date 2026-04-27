package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AppEnterpriseRegistrationDTO extends AppUserRegistrationDTO {

    private String description;

    public AppEnterpriseRegistrationDTO(String login, String password, String email, String phoneNumber,
                                        UserRole role, String address, String description) {
        super(login, password, email, phoneNumber, role, address);
        this.description = description;
    }
}
