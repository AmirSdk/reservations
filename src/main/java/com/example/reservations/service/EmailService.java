package com.example.reservations.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.base-url}")
    private String baseUrl;

    public void sendPasswordResetMail(String to, String token) {
        String url = baseUrl + "/reset-password?token=" + token;

        // Pratique en développement ; à retirer avant une mise en ligne
        log.info("Lien de réinitialisation : {}", url);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("no-reply@reservations.example");
        message.setTo(to);
        message.setSubject("Réinitialisation du mot de passe");
        message.setText("""
                Vous avez demandé la réinitialisation de votre mot de passe.

                Cliquez sur ce lien pour en choisir un nouveau :
                %s

                Ce lien expire dans 1 heure.
                Si vous n'avez rien demandé, ignorez cet e-mail.
                """.formatted(url));

        try {
            mailSender.send(message);
        } catch (MailException e) {
            // On n'affiche rien à l'écran, pour ne pas révéler que l'adresse existe
            log.error("L'e-mail de réinitialisation n'a pas pu être envoyé : {}", e.getMessage());
        }
    }
}
