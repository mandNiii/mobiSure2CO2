package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppAdminDTO extends AppUserDTO {

    private String firstName;

    private String lastName;

    private Long employeeId;

    public AppAdminDTO(Long id, String login, String firstName, String lastName,
                       String email, UserRole role, String address, Long employeeId) {
        super(id, login, email, role, address);
        this.firstName = firstName;
        this.lastName = lastName;
        this.employeeId = employeeId;
    }

}
