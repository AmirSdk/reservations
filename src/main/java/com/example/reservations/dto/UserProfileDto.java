package com.example.reservations.dto;

import com.example.reservations.validation.PasswordForm;
import com.example.reservations.validation.PasswordMatches;
import com.example.reservations.validation.StrongPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

// Seulement les champs que l'utilisateur peut modifier : ni l'id, ni le login, ni le rôle
@Data
@PasswordMatches
public class UserProfileDto implements PasswordForm {

    @NotBlank(message = "Le prénom est obligatoire.")
    @Size(max = 60, message = "Le prénom ne peut pas dépasser 60 caractères.")
    private String firstname;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(max = 60, message = "Le nom ne peut pas dépasser 60 caractères.")
    private String lastname;

    @NotBlank(message = "L'e-mail est obligatoire.")
    @Email(message = "L'e-mail doit être valide.")
    @Size(max = 255, message = "L'e-mail ne peut pas dépasser 255 caractères.")
    private String email;

    @Pattern(regexp = "fr|nl|en", message = "Choisissez une langue.")
    private String langue;

    // Facultatif : vide = mot de passe inchangé
    @StrongPassword
    private String password;

    private String confirmPassword;
}
