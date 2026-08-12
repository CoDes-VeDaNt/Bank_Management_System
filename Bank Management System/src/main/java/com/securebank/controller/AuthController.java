package com.securebank.controller;

import com.securebank.model.Session;
import com.securebank.service.AuthService;

public class AuthController {
    private final AuthService service = new AuthService();

    public Session login(String card, String pin) throws Exception {
        return service.login(card, pin);
    }
}
