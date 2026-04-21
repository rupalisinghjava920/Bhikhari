package com.bhikhari.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Random;

@Service
public class OtpService {

    private HashMap<String, String> otpStorage = new HashMap<>();

    public String sendOtp(String mobile) {
        String otp = String.valueOf(new Random().nextInt(9000) + 1000);
        otpStorage.put(mobile, otp);
//        System.out.println("OTP: " + otp); // console me aayega
        return otp;
    }

    public boolean verifyOtp(String mobile, String otp) {
        return otp.equals(otpStorage.get(mobile));
    }
}