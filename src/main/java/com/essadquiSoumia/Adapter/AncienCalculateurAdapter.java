package com.essadquiSoumia.Adapter;

import com.essadquiSoumia.strategy.PolitiqueTarifaire;

public class AncienCalculateurAdapter implements PolitiqueTarifaire {
    private final AncienCalculateur ancien;

    public AncienCalculateurAdapter(AncienCalculateur ancien) { this.ancien = ancien; }
    public AncienCalculateurAdapter() { this(new AncienCalculateur()); }

    @Override
    public double calculer(double poidsKg, double distanceKm) {
        int grammes = (int) Math.round(poidsKg * 1000);      // arrondi au gramme le plus proche
        return ancien.prixCentimes(grammes, distanceKm) / 100.0; // centimes -> DH
    }
}
