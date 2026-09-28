package com.ashutosh.orderAndInventorySystem.service.auth;

import com.ashutosh.orderAndInventorySystem.DTO.SignUpRequest;
import com.ashutosh.orderAndInventorySystem.model.User;
import com.ashutosh.orderAndInventorySystem.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor

public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;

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

    public String loginUser(SignUpRequest loginUser){
        String username = loginUser.getUsername();
        String password = loginUser.getPassword();

        var request = new UsernamePasswordAuthenticationToken(username, password);
        var authentication = authenticationManager.authenticate(request);

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.
                builder().
                subject("OrderAndInventorySystem").
                issuedAt(now).
                expiresAt(now.plusSeconds(60*60*3)).
                issuer(authentication.getName()).
                build();


        return jwtEncoder.encode(
                JwtEncoderParameters.from(
                        JwsHeader.with(MacAlgorithm.HS256).build(),
                        claims
                )
        ).getTokenValue();

    }




}
