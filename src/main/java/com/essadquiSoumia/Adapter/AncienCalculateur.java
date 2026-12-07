package com.essadquiSoumia.Adapter;

public class AncienCalculateur {
    public int prixCentimes(int poidsGrammes, double distanceKm) {
        return (int) Math.round(600 + 9 * distanceKm + 0.17 * poidsGrammes);
    }
}
