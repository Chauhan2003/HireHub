package com.hirehub.dto.auth;

import com.hirehub.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {

    private UUID userId;
    private String fullName;
    private String email;
    private Role role;
    private String accessToken;
}
