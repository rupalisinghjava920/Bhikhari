package com.bhikhari.repository;

import com.bhikhari.model.Bill;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface BillRepository extends MongoRepository<Bill, String> {
    List<Bill> findByStatus(String status);
    boolean existsByUserIdAndBillingDate(String userId, LocalDate billingDate);
}