package com.essadquiSoumia.model;

import java.util.Objects;

public class Colis {
    private final String reference;
    private final double poidsKg;

    public Colis(String reference, double poidsKg) {
        this.reference = Objects.requireNonNull(reference, "reference");
        if (!(poidsKg > 0)) throw new IllegalArgumentException("Le poids doit etre strictement positif");
        this.poidsKg = poidsKg;
    }

    public String getReference() { return reference; }
    public double getPoidsKg() { return poidsKg; }

    @Override public String toString() { return "Colis[" + reference + ", " + poidsKg + " kg]"; }
}
