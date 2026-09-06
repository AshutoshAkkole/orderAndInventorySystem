package com.ashutosh.orderAndInventorySystem.DTO;

import com.ashutosh.orderAndInventorySystem.model.User;
import lombok.Data;

@Data

public class SignUpRequest {
    private String username;
    private String password;
    private String firstname;
    private String lastname;
    final User.Type userType = User.Type.User;

}
