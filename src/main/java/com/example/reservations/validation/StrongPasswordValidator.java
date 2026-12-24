package com.example.reservations.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.nio.charset.StandardCharsets;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

    // Une minuscule, une majuscule, un chiffre, un caractère spécial, 8 caractères minimum
    private static final String PATTERN =
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z\\d\\s]).{8,}$";

    // BCrypt n'accepte pas plus de 72 octets
    private static final int BCRYPT_MAX_BYTES = 72;

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        // Un champ vide est accepté ici : c'est @NotBlank qui le rend obligatoire
        if (password == null || password.isEmpty()) {
            return true;
        }
        return password.matches(PATTERN)
                && password.getBytes(StandardCharsets.UTF_8).length <= BCRYPT_MAX_BYTES;
    }
}
