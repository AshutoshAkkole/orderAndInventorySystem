package com.ashutosh.orderAndInventorySystem.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Entity
@Data
@Component
@NoArgsConstructor
@AllArgsConstructor

// user is reserved keyword postgresql
@Table(name="users")
public class User {

    public enum Type { Admin, User};

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int Integer;
    String username;
    String firstname;
    String lastname;
    @Enumerated(EnumType.STRING)
    @Column(name="user_type")
    Type userType;
    @Column(name="hash_password")
    String hashPassword;

    public User(String username, String firstname, String lastname, Type userType, String hashPassword){
        this.username = username;
        this.firstname= firstname;
        this.lastname = lastname;
        this.userType = userType;
        this.hashPassword = hashPassword;
    }


}
