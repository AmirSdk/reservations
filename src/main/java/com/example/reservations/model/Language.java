package com.example.reservations.model;

public enum Language {
    FR("Français"),
    NL("Néerlandais"),
    EN("Anglais");

    private final String description;

    Language(String description) {
        this.description = description;
    }

    // Code enregistré dans la table users : fr, nl ou en
    public String getCode() {
        return name().toLowerCase();
    }

    public String getDescription() {
        return description;
    }
}
