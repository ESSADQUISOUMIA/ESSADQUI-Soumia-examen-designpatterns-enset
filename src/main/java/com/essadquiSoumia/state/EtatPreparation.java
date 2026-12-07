package com.essadquiSoumia.state;

import com.essadquiSoumia.decorator.TronconComposant;
import com.essadquiSoumia.model.Expedition;

public class EtatPreparation implements EtatExpedition {
    @Override public String getNom() { return "Preparation"; }

    @Override public void ajouterTroncon(Expedition e, TronconComposant t) {
        e.ajouterTronconInterne(t);
    }
    @Override public void expedier(Expedition e) {
        if (!e.estItineraireValide())
            throw new IllegalStateException("Impossible d'expedier : itineraire invalide");
        e.changerEtat(new EtatEnTransit());
    }
}
