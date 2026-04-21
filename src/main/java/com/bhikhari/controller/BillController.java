package com.bhikhari.controller;

import com.bhikhari.model.Bill;
import com.bhikhari.repository.BillRepository;
import com.bhikhari.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/billing")
public class BillController {

    @Autowired
    private BillingService service;

    @Autowired
    private BillRepository billRepository;

    @PostMapping("/generate")
    public String generateBills() {
        return service.generateBills();
//         "Bills Generated";
    }

    @PostMapping("/pay")
    public String payBill(@RequestParam("billId") String billId) {
        return service.payBill(billId);
    }

    @GetMapping("/all")
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    @PostMapping("/check-default")
    public String checkDefault() {
        return service.checkDefaults();
    }
}
