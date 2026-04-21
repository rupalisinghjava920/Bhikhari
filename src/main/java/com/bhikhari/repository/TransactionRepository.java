package com.bhikhari.repository;

import com.bhikhari.model.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends MongoRepository<Transaction, String> {
    List<Transaction> findByUserIdAndDateBetween(String userId,
                                                 LocalDateTime start,
                                                 LocalDateTime end);
}
