package com.fiabilidev.dto.users;


import com.fiabilidev.domain.users.enums.UserRole;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AppInternalUserRegistrationDTO extends AppUserRegistrationDTO {

    private String firstName;
    private String lastName;

    public AppInternalUserRegistrationDTO(String login, String password, String email, String phoneNumber,
                                          UserRole role, String firstName, String lastName, String address) {
        super(login, password, email, phoneNumber, role, address);
        this.firstName = firstName;
        this.lastName = lastName;
    }

}
