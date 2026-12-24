package com.example.reservations.service;

import com.example.reservations.model.PasswordResetToken;
import com.example.reservations.model.User;
import com.example.reservations.repository.PasswordResetTokenRepository;
import com.example.reservations.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final PasswordResetTokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Crée un jeton valable 1 heure et annule les anciens
    @Transactional
    public String createToken(User user) {
        tokenRepository.deleteByUser(user);

        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setToken(UUID.randomUUID().toString());
        resetToken.setUser(user);
        resetToken.setExpiresAt(LocalDateTime.now().plusHours(1));
        return tokenRepository.save(resetToken).getToken();
    }

    public boolean isValid(String token) {
        return tokenRepository.findByToken(token)
                .filter(resetToken -> !resetToken.isExpired())
                .isPresent();
    }

    // Change le mot de passe et supprime le jeton. Renvoie false si le jeton n'est pas valide
    @Transactional
    public boolean resetPassword(String token, String newPassword) {
        PasswordResetToken resetToken = tokenRepository.findByToken(token).orElse(null);
        if (resetToken == null || resetToken.isExpired()) {
            return false;
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        tokenRepository.deleteByUser(user);
        return true;
    }
}
