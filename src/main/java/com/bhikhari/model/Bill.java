package com.bhikhari.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "bills")
@Data
public class Bill {

    @Id
    private String id;

    private String userId;
    private double totalAmount;

    private LocalDate billingDate;
    private LocalDate dueDate;

    private String status; // PAID / UNPAID
}
