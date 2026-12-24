package com.example.reservations.service;

import com.example.reservations.dto.UserRegistrationDto;
import com.example.reservations.model.User;
import com.example.reservations.model.UserRole;
import com.example.reservations.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
}
