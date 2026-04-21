package com.bhikhari.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    private String id;

    @Indexed(unique = true)
    private String mobileNumber;
    private boolean verified;

    private String aadhaarNumber;
    private String panNumber;

    private String fullName;
    private String address;

    private int cibilScore = 700;

    private double creditLimit = 5000;
    private double usedCredit = 0;
}
