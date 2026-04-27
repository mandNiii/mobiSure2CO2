package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *  DTO class for AppUserEntity but with password this time.
 *  We need it for registration.
 */
@Getter
@Setter
@NoArgsConstructor
public class AppUserRegistrationDTO {

    private String login;
    private String password;
    private String email;
    private UserRole role;
    private String address;
    private String phoneNumber;
    public AppUserRegistrationDTO(String login, String password, String email, String phoneNumber,
                                  UserRole role, String address) {
        this.login = login;
        this.password = password;
        this.email = email;
        this.role = role;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
}
