package com.securebank.controller;

import com.securebank.service.OnboardingService;

public class SignupController {
    private final OnboardingService service = new OnboardingService();

    public OnboardingService.Result create(
            String name, String father, String dob, String gender, String email,
            String marital, String address, String city, String state, String pincode,
            String pan, String aadhaar, String accountType) throws Exception {

        return service.createAccount(name, father, dob, gender, email, marital,
                address, city, state, pincode, pan, aadhaar, accountType);
    }
}
