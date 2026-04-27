package com.fiabilidev.domain.users;

import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.utils.HashUtil;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AppInternalUser extends AppUser {

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "employee_id")
    private Long employeeId;

    public AppInternalUser(String login, String password, String firstName, String lastName,
                           String email, UserRole role, String address, String phoneNumber) {
        super(login, password, email, role, address);
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.employeeId = HashUtil.generateEmployeeId(login, email);
    }

}
