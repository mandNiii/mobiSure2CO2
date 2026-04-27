package com.fiabilidev.domain.users;

import com.fiabilidev.domain.contracts.Contract;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InsuredPerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private boolean isMainInsured;

    @ManyToOne
    @JoinColumn(name = "contract_id")
    private Contract contract;

    public InsuredPerson(String firstName, String lastName, String email, String phoneNumber, boolean isMainInsured,
                         Contract contract) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.isMainInsured = isMainInsured;
        this.contract = contract;
    }

}
