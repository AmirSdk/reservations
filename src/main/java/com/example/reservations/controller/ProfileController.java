package com.example.reservations.controller;

import com.example.reservations.dto.UserProfileDto;
import com.example.reservations.model.Language;
import com.example.reservations.model.User;
import com.example.reservations.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Le compte concerné vient toujours de la session (authentication), jamais du formulaire
@Controller
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;

    @ModelAttribute("languages")
    public Language[] languages() {
        return Language.values();
    }

    // Voir son profil
    @GetMapping("/profile")
    public String showProfile(Authentication authentication, Model model) {
        User user = userService.getByLogin(authentication.getName());
        model.addAttribute("user", user);
        model.addAttribute("language", Language.valueOf(user.getLangue().toUpperCase()).getDescription());
        return "authentication/profile";
    }

    // Formulaire de modification
    @GetMapping("/profile/edit")
    public String showEditForm(Authentication authentication, Model model) {
        User user = userService.getByLogin(authentication.getName());

        UserProfileDto profile = new UserProfileDto();
        profile.setFirstname(user.getFirstname());
        profile.setLastname(user.getLastname());
        profile.setEmail(user.getEmail());
        profile.setLangue(user.getLangue());

        model.addAttribute("profile", profile);
        return "authentication/profile-edit";
    }

    // Enregistrer les modifications
    @PutMapping("/profile")
    public String updateProfile(
            Authentication authentication,
            @Valid @ModelAttribute("profile") UserProfileDto profile,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (userService.isEmailTakenByAnother(profile.getEmail(), authentication.getName())) {
            bindingResult.rejectValue("email", "taken", "Cet e-mail est déjà utilisé.");
        }
        if (bindingResult.hasErrors()) {
            model.addAttribute("errorMessage", "Échec de la modification du profil !");
            return "authentication/profile-edit";
        }

        userService.updateProfile(authentication.getName(), profile);
        redirectAttributes.addFlashAttribute("successMessage", "Profil mis à jour avec succès.");
        return "redirect:/profile";
    }

    // Supprimer son compte
    @DeleteMapping("/profile")
    public String deleteAccount(
            Authentication authentication,
            HttpServletRequest request,
            HttpServletResponse response,
            RedirectAttributes redirectAttributes) {

        if (request.isUserInRole("ADMIN")) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Un administrateur ne peut pas supprimer son propre compte.");
            return "redirect:/profile";
        }

        userService.deleteByLogin(authentication.getName());
        // Déconnecte l'utilisateur et ferme sa session
        new SecurityContextLogoutHandler().logout(request, response, authentication);

        redirectAttributes.addFlashAttribute("successMessage", "Votre compte a été supprimé.");
        return "redirect:/";
    }
}
