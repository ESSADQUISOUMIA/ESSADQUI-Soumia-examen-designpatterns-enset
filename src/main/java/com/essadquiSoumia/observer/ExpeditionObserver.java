package com.essadquiSoumia.observer;

import com.essadquiSoumia.model.Expedition;

public interface ExpeditionObserver {
    void mettreAJour(Expedition expedition, String ancienEtat, String nouvelEtat);
}
