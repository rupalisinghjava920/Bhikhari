package com.bhikhari.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SchedulerService {

    @Autowired
    private BillingService billingService;

    // 1st of every month
    @Scheduled(cron = "0 0 0 1 * ?")
    public void runBilling() {
        billingService.generateBills();
    }

    // daily check
    @Scheduled(cron = "0 0 1 * * ?")
    public void checkDefaults() {
        billingService.checkDefaults();
    }

//    @Scheduled(fixedRate = 10000) // every 10 sec
//    public void runBilling() {
//        System.out.println("Auto Billing Running...");
//        billingService.generateBills();
//    }
//
//    @Scheduled(fixedRate = 15000) // every 15 sec
//    public void checkDefaults() {
//        System.out.println("Auto Default Check Running...");
//        billingService.checkDefaults();
//    }
}