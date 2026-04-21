package com.bhikhari.service;

import com.bhikhari.model.Bill;
import com.bhikhari.model.Transaction;
import com.bhikhari.model.User;
import com.bhikhari.repository.BillRepository;
import com.bhikhari.repository.TransactionRepository;
import com.bhikhari.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillingService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private TransactionRepository txnRepo;

    @Autowired
    private BillRepository billRepo;

    // ===================== BILL GENERATE =====================
    public String generateBills() {

        List<User> users = userRepo.findAll();

        if (users.isEmpty()) {
            return "No users found";
        }

        for (User user : users) {

            // ✅ Current month transactions
            LocalDateTime start = LocalDate.now().withDayOfMonth(1).atStartOfDay();
            LocalDateTime end = LocalDateTime.now();

            List<Transaction> txns =
                    txnRepo.findByUserIdAndDateBetween(user.getId(), start, end);

            // ✅ Debug
            System.out.println("User: " + user.getId());
            System.out.println("Transactions: " + txns.size());

            if (txns.isEmpty()) {
                continue; // skip user
            }

            double total = txns.stream()
                    .mapToDouble(Transaction::getAmount)
                    .sum();

            System.out.println("Total Amount: " + total);

            // ✅ Check if bill already exists for this month
            boolean billExists = billRepo.existsByUserIdAndBillingDate(
                    user.getId(), LocalDate.now()
            );

            if (billExists) {
                System.out.println("Bill already exists for user: " + user.getId());
                continue;
            }

            // ✅ Create bill
            Bill bill = new Bill();
            bill.setUserId(user.getId());
            bill.setTotalAmount(total);
            bill.setBillingDate(LocalDate.now());
            bill.setDueDate(LocalDate.now().plusDays(20));
            bill.setStatus("UNPAID");

            billRepo.save(bill);
        }

        return "Bills Generated Successfully";
    }

    // ===================== BILL PAYMENT =====================
    public String payBill(String billId) {

        Bill bill = billRepo.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        if ("PAID".equals(bill.getStatus())) {
            return "Already Paid";
        }

        User user = userRepo.findById(bill.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Update bill
        bill.setStatus("PAID");
        billRepo.save(bill);

        // ✅ Reset credit
        user.setUsedCredit(0);

        // ✅ Increase credit limit (20%)
        user.setCreditLimit(user.getCreditLimit() * 1.2);

        userRepo.save(user);

        return "Bill Paid Successfully";
    }

    // ===================== CHECK DEFAULT =====================
    public String checkDefaults() {

        List<Bill> bills = billRepo.findByStatus("UNPAID");

        for (Bill bill : bills) {

            // ✅ YAHAN lagana hai
            System.out.println("Checking bill: " + bill.getId());

            if (LocalDate.now().isAfter(bill.getDueDate())) {

                System.out.println("Default detected for user: " + bill.getUserId());

                User user = userRepo.findById(bill.getUserId())
                        .orElseThrow(() -> new RuntimeException("User not found"));

                user.setCibilScore(user.getCibilScore() - 50);

                userRepo.save(user);
            }
        }

        return "Default check completed";
    }
}