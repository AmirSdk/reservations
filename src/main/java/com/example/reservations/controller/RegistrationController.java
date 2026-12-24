package com.example.reservations.controller;

import com.example.reservations.dto.UserRegistrationDto;
import com.example.reservations.model.Language;
import com.example.reservations.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class RegistrationController {

    private final UserService userService;

    // Disponible dans toutes les pages de ce contrôleur
    @ModelAttribute("languages")
    public Language[] languages() {
        return Language.values();
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "authentication/register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") UserRegistrationDto user,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (userService.isLoginTaken(user.getLogin())) {
            bindingResult.rejectValue("login", "taken", "Ce login est déjà utilisé.");
        }
        if (userService.isEmailTaken(user.getEmail())) {
            bindingResult.rejectValue("email", "taken", "Cet e-mail est déjà utilisé.");
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("errorMessage", "Échec de l'inscription ! Vérifiez le formulaire.");
            return "authentication/register";
        }

        userService.register(user);
        redirectAttributes.addFlashAttribute("successMessage",
                "Inscription réussie ! Vous pouvez vous connecter.");
        return "redirect:/login";
    }
}
