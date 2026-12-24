package com.example.reservations.dto;

import com.example.reservations.validation.PasswordForm;
import com.example.reservations.validation.PasswordMatches;
import com.example.reservations.validation.StrongPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

// Objet utilisé par le formulaire d'inscription, à la place de l'entité User
@Data
@PasswordMatches
public class UserRegistrationDto implements PasswordForm {

    @NotBlank(message = "Le prénom est obligatoire.")
    @Size(max = 60, message = "Le prénom ne peut pas dépasser 60 caractères.")
    private String firstname;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(max = 60, message = "Le nom ne peut pas dépasser 60 caractères.")
    private String lastname;

    @Pattern(regexp = "[A-Za-z0-9._-]{4,20}",
            message = "Le login doit contenir entre 4 et 20 caractères (lettres, chiffres, point, tiret).")
    private String login;

    @NotBlank(message = "L'e-mail est obligatoire.")
    @Email(message = "L'e-mail doit être valide.")
    @Size(max = 255, message = "L'e-mail ne peut pas dépasser 255 caractères.")
    private String email;

    @Pattern(regexp = "fr|nl|en", message = "Choisissez une langue.")
    private String langue;

    @NotBlank(message = "Le mot de passe est obligatoire.")
    @StrongPassword
    private String password;

    private String confirmPassword;
}
