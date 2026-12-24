package com.example.reservations.service;

import com.example.reservations.dto.UserProfileDto;
import com.example.reservations.dto.UserRegistrationDto;
import com.example.reservations.model.User;
import com.example.reservations.model.UserRole;
import com.example.reservations.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public boolean isLoginTaken(String login) {
        return userRepository.existsByLogin(login);
    }

    public boolean isEmailTaken(String email) {
        return userRepository.existsByEmail(email);
    }

    // Tout nouvel inscrit est un simple membre
    public void register(UserRegistrationDto dto) {
        User user = new User();
        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setLogin(dto.getLogin());
        user.setEmail(dto.getEmail());
        user.setLangue(dto.getLangue());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(UserRole.MEMBER);
        userRepository.save(user);
    }

    public User getByLogin(String login) {
        return userRepository.findByLogin(login)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Utilisateur introuvable"));
    }

    // L'e-mail appartient-il déjà à quelqu'un d'autre ?
    public boolean isEmailTakenByAnother(String email, String login) {
        return userRepository.existsByEmailAndLoginNot(email, login);
    }

    // Le login et le rôle ne changent jamais ici
    public void updateProfile(String login, UserProfileDto dto) {
        User user = getByLogin(login);
        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setEmail(dto.getEmail());
        user.setLangue(dto.getLangue());

        // Champ vide : on garde l'ancien mot de passe
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        userRepository.save(user);
    }

    public void deleteByLogin(String login) {
        userRepository.delete(getByLogin(login));
    }
}
