package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AppClientRegistrationDTO extends AppUserRegistrationDTO {

    private String firstName;
    private String lastName;

    public AppClientRegistrationDTO(String login, String password, String email, String phoneNumber,
                                    UserRole role, String address, String firstName, String lastName) {
        super(login, password, email, phoneNumber, role, address);
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
