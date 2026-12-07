package com.essadquiSoumia.decorator;

import com.essadquiSoumia.model.Site;
import com.essadquiSoumia.strategy.PolitiqueTarifaire;
import com.essadquiSoumia.strategy.TarifStandard;

import java.util.Objects;

/** ConcreteComponent : delegue le calcul a sa politique (Strategy). */
public class Troncon implements TronconComposant {
    private final Site depart;
    private final Site arrivee;
    private final double distanceKm;
    private PolitiqueTarifaire politique;

    public Troncon(Site depart, Site arrivee, double distanceKm, PolitiqueTarifaire politique) {
        this.depart = Objects.requireNonNull(depart, "depart");
        this.arrivee = Objects.requireNonNull(arrivee, "arrivee");
        if (!(distanceKm > 0)) throw new IllegalArgumentException("La distance doit etre strictement positive");
        this.distanceKm = distanceKm;
        this.politique = Objects.requireNonNull(politique, "politique");
    }
    public Troncon(Site depart, Site arrivee, double distanceKm) {
        this(depart, arrivee, distanceKm, new TarifStandard());
    }

    @Override public Site getDepart() { return depart; }
    @Override public Site getArrivee() { return arrivee; }
    @Override public double getDistanceKm() { return distanceKm; }
    @Override public void setPolitique(PolitiqueTarifaire p) { this.politique = Objects.requireNonNull(p); }
    @Override public double calculerCout(double poidsKg) { return politique.calculer(poidsKg, distanceKm); }
    @Override public String getDescription() {
        return depart.getNom() + " -> " + arrivee.getNom() + " (" + distanceKm + " km)";
    }
}
