package com.aliounetri.artistlink.security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRequest {
    @NotBlank
    @Email(message = "Email invalide")
    private String email;
    @NotBlank
    private String password;
}
