package com.example.reservations.model;

public enum UserRole {
    ADMIN("Administrateur"),
    MEMBER("Membre"),
    AFFILIATE("Affilié"),
    PRESS("Critique de presse"),
    PRODUCER("Producteur");

    private final String value;

    UserRole(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
