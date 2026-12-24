package com.example.reservations.controller;

import com.example.reservations.model.Artist;
import com.example.reservations.service.ArtistService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@Controller
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    // Liste des artistes
    @GetMapping("/artists")
    public String listArtists(Model model) {
        model.addAttribute("artists", artistService.getAllArtists());
        return "artists/list";
    }

    // Fiche d'un artiste
    @GetMapping("/artists/{id}")
    public String showArtist(@PathVariable Long id, Model model) {
        model.addAttribute("artist", artistService.getArtist(id));
        return "artists/show";
    }

    // Formulaire d'ajout
    @GetMapping("/artists/new")
    public String showCreateForm(Model model) {
        model.addAttribute("artist", new Artist());
        return "artists/create";
    }

    // Enregistrement d'un nouvel artiste
    @PostMapping("/artists")
    public String createArtist(
            @Valid @ModelAttribute("artist") Artist artist,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "artists/create";
        }

        artistService.addArtist(artist);
        return "redirect:/artists";
    }

    // Formulaire de modification
    @GetMapping("/artists/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("artist", artistService.getArtist(id));
        return "artists/edit";
    }

    // Enregistrement des modifications
    @PutMapping("/artists/{id}")
    public String updateArtist(
            @PathVariable Long id,
            @Valid @ModelAttribute("artist") Artist artist,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "artists/edit";
        }

        artistService.updateArtist(id, artist);
        return "redirect:/artists/" + id;
    }

    // Suppression d'un artiste
    @DeleteMapping("/artists/{id}")
    public String deleteArtist(@PathVariable Long id) {
        artistService.deleteArtist(id);
        return "redirect:/artists";
    }
}
