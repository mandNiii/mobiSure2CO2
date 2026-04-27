package com.fiabilidev.dto.users;

import com.fiabilidev.domain.users.enums.UserRole;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AppInternalUserDTO extends AppUserDTO {

        private String firstName;

        private String lastName;

        private String phoneNumber;

        private Long employeeId;

        public AppInternalUserDTO(Long id, String login, String firstName, String lastName, String email,
                                  UserRole role, String phoneNumber, String address, Long employeeId) {
            super(id, login, email, role, address);
            this.firstName = firstName;
            this.lastName = lastName;
            this.phoneNumber = phoneNumber;
            this.employeeId = employeeId;
        }
}
