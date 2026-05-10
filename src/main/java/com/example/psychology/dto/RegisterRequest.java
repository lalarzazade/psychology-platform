package com.example.psychology.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RegisterRequest {
    @NotBlank(message = "Ad bos ola bilmez")
    @Size(min = 3, max = 20, message = "Ad 3 ve 20 araliginda ola biler")
    private String name;

    @NotBlank(message ="Email bos ola bilmez")
    @Email(message = "Email duzgun formatda olmalidir")
    private String email;

    @NotBlank(message = "Password bos ola bilmez")
    @Size(min = 8, max = 16, message = "8-16 araliginda olmalidir ")
    private String password;
}
