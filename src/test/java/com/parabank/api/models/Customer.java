package com.parabank.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Customer {
    private int id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String ssn;
}