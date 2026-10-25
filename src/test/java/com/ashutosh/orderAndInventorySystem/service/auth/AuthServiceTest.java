package com.ashutosh.orderAndInventorySystem.service.auth;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthServiceTest {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    @Test
    void passwordMatches(){
        String password = "aback";
        String hash = passwordEncoder.encode(password);
        assertTrue(passwordEncoder.matches(password, hash));
    }
}
