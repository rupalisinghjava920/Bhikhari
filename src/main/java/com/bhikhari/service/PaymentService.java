package com.bhikhari.service;

import com.bhikhari.model.Transaction;
import com.bhikhari.model.User;
import com.bhikhari.repository.TransactionRepository;
import com.bhikhari.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private TransactionRepository txnRepo;

    public String pay(String mobileNumber, double amount) {

        User user = userRepo.findByMobileNumber(mobileNumber).orElseThrow();

        if (user.getCreditLimit() - user.getUsedCredit() < amount) {
            return "Insufficient Credit";
        }

        user.setUsedCredit(user.getUsedCredit() + amount);
        userRepo.save(user);

        Transaction txn = new Transaction();
        txn.setUserId(user.getId());
        txn.setAmount(amount);
        txn.setDate(LocalDateTime.now());

        txnRepo.save(txn);

        return "Payment Success";
    }

}
