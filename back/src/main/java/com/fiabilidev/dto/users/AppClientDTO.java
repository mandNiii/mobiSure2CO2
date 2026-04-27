package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;

import com.fiabilidev.dto.contracts.ContractDTO;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class AppClientDTO extends AppUserDTO {

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private Set<ContractDTO> contracts = new HashSet<>();

    public AppClientDTO(Long id, String login, String firstName, String lastName, String email,
            String phoneNumber, String address, UserRole role) {
        super(id, login, email, role, address);
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }
}
