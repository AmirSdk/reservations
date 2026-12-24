package com.example.reservations.dto;

import com.example.reservations.validation.PasswordForm;
import com.example.reservations.validation.PasswordMatches;
import com.example.reservations.validation.StrongPassword;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@PasswordMatches
public class ResetPasswordDto implements PasswordForm {

    @NotBlank(message = "Le lien est incomplet.")
    private String token;

    @NotBlank(message = "Le mot de passe est obligatoire.")
    @StrongPassword
    private String password;

    private String confirmPassword;
}
