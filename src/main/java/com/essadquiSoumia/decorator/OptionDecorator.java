package com.essadquiSoumia.decorator;

import com.essadquiSoumia.model.Site;
import com.essadquiSoumia.strategy.PolitiqueTarifaire;

/** Decorator abstrait : delegue tout a l'enveloppe. */
public abstract class OptionDecorator implements TronconComposant {
    protected final TronconComposant enveloppe;

    protected OptionDecorator(TronconComposant enveloppe) { this.enveloppe = enveloppe; }

    @Override public Site getDepart() { return enveloppe.getDepart(); }
    @Override public Site getArrivee() { return enveloppe.getArrivee(); }
    @Override public double getDistanceKm() { return enveloppe.getDistanceKm(); }
    @Override public void setPolitique(PolitiqueTarifaire p) { enveloppe.setPolitique(p); }
}
