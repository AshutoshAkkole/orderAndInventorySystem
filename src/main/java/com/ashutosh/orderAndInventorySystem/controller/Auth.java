package com.ashutosh.orderAndInventorySystem.controller;


import com.ashutosh.orderAndInventorySystem.DTO.SignUpRequest;
import com.ashutosh.orderAndInventorySystem.service.auth.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")

public class Auth {

    AuthService authService;

    @Autowired
    public Auth(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody SignUpRequest loginRequest) {

        String token;

        try {
            token = authService.loginUser(loginRequest);
            return ResponseEntity.status(HttpStatus.OK).body(token);
        }catch (Exception e){
            System.out.println("Error occurred: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignUpRequest signUpRequest) {

        int status;

        try {
            status = authService.registerUser(signUpRequest);

            if (status == 200) {
                return ResponseEntity.status(HttpStatus.OK).body("sign up successful");
            }

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Sign up failed");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unknown Error");
        }

    }
}
