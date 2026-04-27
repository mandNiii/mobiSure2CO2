package com.fiabilidev.domain.users;

import com.fiabilidev.domain.users.enums.UserRole;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AppEnterprise extends AppUser {


    private String description;

    public AppEnterprise(String login, String password, String email, UserRole role,
                         String address, String description) {
        super(login, password, email, role, address);
        this.description = description;
    }

}
