package com.bhikhari.controller;

import com.bhikhari.model.Transaction;
import com.bhikhari.repository.TransactionRepository;
import com.bhikhari.service.PaymentService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private TransactionRepository transactionRepository;

    @PostMapping("/pay")
    public String pay(@RequestParam String mobileNumber,
                      @RequestParam double amount) {

        return paymentService.pay(mobileNumber, amount);
    }

    @GetMapping("/all")
    public List<Transaction> getAllTransaction(){
        return transactionRepository.findAll();
    }
}