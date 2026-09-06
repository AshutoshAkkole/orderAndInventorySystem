package com.ashutosh.orderAndInventorySystem.service;

import com.ashutosh.orderAndInventorySystem.DTO.SignUpRequest;
import com.ashutosh.orderAndInventorySystem.model.User;
import com.ashutosh.orderAndInventorySystem.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public int registerUser(SignUpRequest signUpRequest){
        String firstname = signUpRequest.getFirstname();
        String lastname = signUpRequest.getLastname();
        String username = signUpRequest.getUsername();
        String password = signUpRequest.getPassword();
        User.Type accountType = signUpRequest.getUserType();

        try{
            String hashPassword = passwordEncoder.encode(password);
            User newUser = new User(username, firstname, lastname, accountType, hashPassword);
            userRepo.save(newUser);
            return 200;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return 500;
        }

    }
}
