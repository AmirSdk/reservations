package com.example.reservations.controller;

import com.example.reservations.dto.ResetPasswordDto;
import com.example.reservations.repository.UserRepository;
import com.example.reservations.service.EmailService;
import com.example.reservations.service.PasswordResetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class PasswordResetController {

    private static final String INVALID_LINK = "Ce lien n'est pas valide ou a expiré. Refaites une demande.";

    private final UserRepository userRepository;
    private final PasswordResetService passwordResetService;
    private final EmailService emailService;

    // Formulaire « Mot de passe oublié »
    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "authentication/forgot-password";
    }

    // Même réponse que l'adresse existe ou non, pour ne pas révéler qui est inscrit
    @PostMapping("/forgot-password")
    public String sendResetLink(@RequestParam String email, RedirectAttributes redirectAttributes) {
        userRepository.findByEmail(email.trim()).ifPresent(user -> {
            String token = passwordResetService.createToken(user);
            emailService.sendPasswordResetMail(user.getEmail(), token);
        });

        redirectAttributes.addFlashAttribute("successMessage",
                "Si cette adresse existe, un e-mail de réinitialisation a été envoyé.");
        return "redirect:/login";
    }

    // Formulaire ouvert depuis le lien reçu par e-mail
    @GetMapping("/reset-password")
    public String showResetPasswordForm(
            @RequestParam(defaultValue = "") String token,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (!passwordResetService.isValid(token)) {
            redirectAttributes.addFlashAttribute("errorMessage", INVALID_LINK);
            return "redirect:/forgot-password";
        }

        ResetPasswordDto form = new ResetPasswordDto();
        form.setToken(token);
        model.addAttribute("form", form);
        return "authentication/reset-password";
    }

    @PostMapping("/reset-password")
    public String resetPassword(
            @Valid @ModelAttribute("form") ResetPasswordDto form,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "authentication/reset-password";
        }

        if (!passwordResetService.resetPassword(form.getToken(), form.getPassword())) {
            redirectAttributes.addFlashAttribute("errorMessage", INVALID_LINK);
            return "redirect:/forgot-password";
        }

        redirectAttributes.addFlashAttribute("successMessage",
                "Votre mot de passe a été modifié. Vous pouvez vous connecter.");
        return "redirect:/login";
    }
}
