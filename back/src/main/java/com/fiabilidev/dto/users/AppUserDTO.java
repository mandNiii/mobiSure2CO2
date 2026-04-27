package com.fiabilidev.dto.users;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fiabilidev.domain.users.enums.UserRole;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO object representing the User entity without the password.
 * <p>
 * This class uses Jackson annotations to enable polymorphic deserialization.
 * When receiving JSON data, Jackson automatically determines the appropriate
 * subclass (e.g., {@code AppClientDTO}, {@code AppInternalUserDTO}) based on the "role" field.
 * This approach helps preserve the specific attributes of user subtypes during
 * serialization and deserialization processes.
 */
@Getter
@Setter
@NoArgsConstructor
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "role"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = AppClientDTO.class, name = "ROLE_CLIENT"),
        @JsonSubTypes.Type(value = AppInternalUserDTO.class, name = "ROLE_INTERNAL_USER")
})
public class AppUserDTO {

    private Long id;

    private String login;

    private String email;

    private UserRole role;

    private String address;

    private boolean hasToChangePassword;


    public AppUserDTO(Long id, String login, String email, UserRole role, String address) {
        this.id = id;
        this.login = login;
        this.email = email;
        this.role = role;
        this.address = address;
        this.hasToChangePassword = false;
    }

}
