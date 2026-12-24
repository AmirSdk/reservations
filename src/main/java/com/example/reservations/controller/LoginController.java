package com.example.reservations.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    // Le POST /login est traité par Spring Security
    @GetMapping("/login")
    public String login(
            @RequestParam(defaultValue = "false") boolean loginRequired,
            @RequestParam(defaultValue = "false") boolean loginError,
            @RequestParam(defaultValue = "false") boolean logoutSuccess,
            Model model) {

        if (loginRequired) {
            model.addAttribute("errorMessage", "Vous devez vous connecter pour avoir accès.");
        }
        if (loginError) {
            model.addAttribute("errorMessage", "Échec de la connexion !");
        }
        if (logoutSuccess) {
            model.addAttribute("successMessage", "Vous êtes déconnecté avec succès.");
        }
        return "authentication/login";
    }
}
