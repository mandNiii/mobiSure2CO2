package com.fiabilidev.domain.users;

import com.fiabilidev.domain.users.enums.UserRole;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entity representing an application user.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
public class AppUser {

    /**
     * Constructor with parameters.
     *
     * @param login the login of the user
     * @param password the password of the user
     * @param email the email of the user
     * @param role the role of the user
     */
    public AppUser(String login, String password, String email, UserRole role, String address) {
        this.login = login;
        this.password = password;
        this.email = email;
        this.role = role;
        this.address = address;
        this.hasToChangePassword = false;
    }

    /**
     * The unique identifier for the user.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The login of the user.
     */
    @Column(nullable = false)
    private String login;

    /**
     * The password of the user.
     */
    @Column(nullable = false)
    private String password;

    @Column(name = "has_to_change_password")
    private boolean hasToChangePassword;

    /**
     * The email of the user.
     */
    @Column(nullable = false)
    private String email;

    /**
     * The role of the user.
     */
    @Column(nullable = false)
    private UserRole role;

    /**
     * The address of the client.
     */
    @Column(nullable = false)
    private String address;


    /**
     * Checks if this user is equal to another object.
     *
     * @param o the object to compare to
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (this == o) {
            return true;
        }
        AppUser appUser = (AppUser) o;
        return id.equals(appUser.id);
    }

    /**
     * Returns the hash code of this user.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
