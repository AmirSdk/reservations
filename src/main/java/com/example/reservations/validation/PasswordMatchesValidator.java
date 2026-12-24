package com.example.reservations.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, PasswordForm> {

    @Override
    public boolean isValid(PasswordForm form, ConstraintValidatorContext context) {
        String password = form.getPassword() == null ? "" : form.getPassword();
        String confirmation = form.getConfirmPassword() == null ? "" : form.getConfirmPassword();
        return password.equals(confirmation);
    }
}
