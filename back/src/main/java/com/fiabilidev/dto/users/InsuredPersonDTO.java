package com.fiabilidev.dto.users;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InsuredPersonDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String phoneNumber;
    @JsonProperty("isMainInsured")
    private boolean isMainInsured;
}
