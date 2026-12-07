package com.essadquiSoumia.decorator;

import com.essadquiSoumia.model.Site;
import com.essadquiSoumia.strategy.PolitiqueTarifaire;

/** Component du pattern Decorator. */
public interface TronconComposant {
    Site getDepart();
    Site getArrivee();
    double getDistanceKm();
    void setPolitique(PolitiqueTarifaire politique);
    double calculerCout(double poidsKg);
    String getDescription();
}
