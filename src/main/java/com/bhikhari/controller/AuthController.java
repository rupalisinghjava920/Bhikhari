package com.bhikhari.controller;

import com.bhikhari.model.User;
import com.bhikhari.repository.UserRepository;
import com.bhikhari.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private OtpService otpService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam("mobileNumber") String mobileNumber) {
        String otp= otpService.sendOtp(mobileNumber);
        System.out.println("OTP sent to " + mobileNumber + ": " + otp);
        return otp;
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam("mobileNumber") String mobile,
                            @RequestParam String otp,
                            @RequestParam(required = false) String fullName,
                            @RequestParam(required = false) String aadhaarNumber,
                            @RequestParam(required = false) String panNumber,
                            @RequestParam(required = false) String address)  {

        if (otpService.verifyOtp(mobile, otp)) {

            User user = userRepository.findByMobileNumber(mobile)
                    .orElse(new User());

            user.setMobileNumber(mobile);
            user.setVerified(true);

            // Set extra fields
            if(fullName != null) user.setFullName(fullName);
            if(aadhaarNumber != null) user.setAadhaarNumber(aadhaarNumber);
            if(panNumber != null) user.setPanNumber(panNumber);
            if(address != null) user.setAddress(address);

            userRepository.save(user);

            return "Login & Profile Saved Successfully";
        }
        return "Invalid OTP";
    }

//    @GetMapping("/all")
//    public List<User> getAllUser(){
//        return userRepository.findAll();
//    }

    @GetMapping("/all")
    public List<User> getAllUser(){
        List<User> users = userRepository.findAll();
        System.out.println("All verified users:");
        users.forEach(u -> System.out.println(u.getMobileNumber()));
        return users;
    }
}
