package com.example.reservations.service;

import com.example.reservations.model.Artist;
import com.example.reservations.repository.ArtistRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ArtistService {

    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }

    // Renvoie l'artiste, ou une erreur 404 s'il n'existe pas
    public Artist getArtist(Long id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Artiste introuvable : " + id));
    }

    public void addArtist(Artist artist) {
        // L'id est généré par MySQL : on ignore celui qu'un formulaire enverrait
        artist.setId(null);
        artistRepository.save(artist);
    }

    public void updateArtist(Long id, Artist artist) {
        Artist existingArtist = getArtist(id);
        existingArtist.setFirstname(artist.getFirstname());
        existingArtist.setLastname(artist.getLastname());
        artistRepository.save(existingArtist);
    }

    public void deleteArtist(Long id) {
        artistRepository.delete(getArtist(id));
    }
}
