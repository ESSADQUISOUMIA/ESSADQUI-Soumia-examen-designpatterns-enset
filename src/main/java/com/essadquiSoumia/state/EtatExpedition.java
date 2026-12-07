package com.essadquiSoumia.state;

import com.essadquiSoumia.decorator.TronconComposant;
import com.essadquiSoumia.model.Expedition;


public interface EtatExpedition {
    String getNom();

    default void ajouterTroncon(Expedition e, TronconComposant t) {
        throw new OperationInterditeException("ajouterTroncon", getNom());
    }
    default void expedier(Expedition e) {
        throw new OperationInterditeException("expedier", getNom());
    }
    default void confirmerLivraison(Expedition e) {
        throw new OperationInterditeException("confirmerLivraison", getNom());
    }
}
