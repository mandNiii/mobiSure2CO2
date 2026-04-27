package com.fiabilidev.domain.contracts;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fiabilidev.domain.users.AppInternalUser;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AssistanceFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate openingDate;
    private LocalDate closingDate;
    private String description;
    private Double financialTracking;

    @OneToOne
    @JoinColumn(name = "assistance_id")
    private Assistance assistance;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private AppInternalUser employee;

    @ElementCollection
    private List<String> comments = new ArrayList<>();

    public void addComment(String comment) {
        this.comments.add(comment);
    }

    public AssistanceFile(Assistance assistance, AppInternalUser employee, String description, Double financialTracking) {
        this.openingDate = LocalDate.now();
        this.assistance = assistance;
        this.employee = employee;
        this.description = description;
        this.financialTracking = financialTracking;
    }

    public void closeFile() {
        this.closingDate = LocalDate.now();
    }

}
