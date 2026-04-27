package com.fiabilidev.domain.users;

import com.fiabilidev.domain.folders.ClientFolder;
import com.fiabilidev.domain.users.enums.UserRole;
import com.fiabilidev.domain.contracts.Contract;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * Entity representing a client in the application.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class AppClient extends AppUser {

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    /**
     * The phone number of the client.
     */
    @Column(name = "phone_number")
    private String phoneNumber;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private Set<Contract> contracts = new HashSet<>();

    @OneToOne
    @JoinColumn(name = "folder_id")
    private ClientFolder folder;

    /**
     * Constructor with parameters.
     *
     * @param login the login of the client
     * @param password the password of the client
     * @param firstName the first name of the client
     * @param lastName the last name of the client
     * @param email the email of the client
     * @param phoneNumber the phone number of the client
     * @param address the address of the client
     */
    public AppClient(String login, String password, String firstName, String lastName, String email,
                     String phoneNumber, UserRole role, String address) {
        super(login, password, email, role, address);
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    public void addContract(Contract contract) {
        contracts.add(contract);
        contract.setClient(this);
    }

    public void removeContract(Contract contract) {
        contracts.remove(contract);
        contract.setClient(null);
    }

}