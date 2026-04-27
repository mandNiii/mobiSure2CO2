package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppEnterpriseDTO extends AppUserDTO {

    private String description;
    public AppEnterpriseDTO(Long id, String login, String email, UserRole role, String address, String description) {
        super(id, login, email, role, address);
        this.description = description;
    }
}
