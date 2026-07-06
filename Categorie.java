package com.emimarket;

public enum Categorie {
    
    Electronique("Electronique."),
    Livre("Livre"),
    MODE("Mode."),
    Autre("Autre.");

    private final String description;

    private Categorie(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }
}
