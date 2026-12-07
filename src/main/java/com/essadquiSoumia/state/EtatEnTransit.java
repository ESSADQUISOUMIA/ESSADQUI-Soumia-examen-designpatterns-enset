package com.essadquiSoumia.state;

import com.essadquiSoumia.model.Expedition;

public class EtatEnTransit implements EtatExpedition {
    @Override public String getNom() { return "En transit"; }

    @Override public void confirmerLivraison(Expedition e) {
        e.changerEtat(new EtatLivree());
    }
}
