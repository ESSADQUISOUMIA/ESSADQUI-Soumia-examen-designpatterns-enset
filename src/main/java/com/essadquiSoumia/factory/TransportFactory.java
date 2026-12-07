
package com.essadquiSoumia.factory;

import com.essadquiSoumia.decorator.Troncon;
import com.essadquiSoumia.model.Site;
import com.essadquiSoumia.strategy.PolitiqueTarifaire;

public abstract class TransportFactory {

    // Factory Method
    protected abstract PolitiqueTarifaire creerPolitiqueTarifaire();

    // Création du tronçon
    public Troncon creerTroncon(
            Site depart,
            Site arrivee,
            double distanceKm) {

        return new Troncon(
                depart,
                arrivee,
                distanceKm,
                creerPolitiqueTarifaire()
        );
    }
}
