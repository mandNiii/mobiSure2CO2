package com.fiabilidev.domain.contracts;

import com.fiabilidev.domain.contracts.enums.AssistanceStatus;
import com.fiabilidev.domain.contracts.enums.AssistanceType;
import com.fiabilidev.domain.users.AppInternalUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Assistance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String assistanceReferenceNumber;
    private LocalDateTime requestDate;
    private AssistanceType type;
    private AssistanceStatus status;
    private String description;

    @ManyToOne
    @JoinColumn(name = "contract_id")
    private Contract contract;

    @OneToOne(mappedBy = "assistance")
    private AssistanceFile file;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private AppInternalUser employee;

}
