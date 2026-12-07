package com.essadquiSoumia.model;

import com.essadquiSoumia.decorator.TronconComposant;
import com.essadquiSoumia.observer.ExpeditionObserver;
import com.essadquiSoumia.state.EtatExpedition;
import com.essadquiSoumia.state.EtatPreparation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class Expedition {
    private final Colis colis;
    private final List<TronconComposant> itineraire = new ArrayList<>();
    private final List<ExpeditionObserver> observers = new CopyOnWriteArrayList<>();
    private EtatExpedition etat = new EtatPreparation();

    public Expedition(Colis colis) {
        this.colis = Objects.requireNonNull(colis, "colis");
    }


    public void ajouterTroncon(TronconComposant t) { etat.ajouterTroncon(this, t); }
    public void expedier() { etat.expedier(this); }
    public void confirmerLivraison() { etat.confirmerLivraison(this); }

    public void ajouterTronconInterne(TronconComposant t) {
        Objects.requireNonNull(t, "troncon");
        if (!itineraire.isEmpty()) {
            TronconComposant dernier = itineraire.get(itineraire.size() - 1);
            if (!dernier.getArrivee().equals(t.getDepart()))
                throw new IllegalArgumentException("Itineraire invalide : l'arrivee de "
                        + dernier.getArrivee().getNom() + " ne correspond pas au depart de "
                        + t.getDepart().getNom());
        }
        itineraire.add(t);
    }


    public void changerEtat(EtatExpedition nouvelEtat) {
        String ancien = etat.getNom();
        this.etat = nouvelEtat;
        for (ExpeditionObserver o : observers) o.mettreAJour(this, ancien, nouvelEtat.getNom());
    }

    public boolean estItineraireValide() {
        if (itineraire.isEmpty()) return false;
        for (int i = 1; i < itineraire.size(); i++)
            if (!itineraire.get(i - 1).getArrivee().equals(itineraire.get(i).getDepart())) return false;
        return true;
    }

    public double estimerCout() {
        if (!estimationDisponible())
            throw new IllegalStateException("Estimation impossible : itineraire invalide");
        double total = 0;
        for (TronconComposant t : itineraire) total += t.calculerCout(colis.getPoidsKg());
        return total;
    }

    public boolean estimationDisponible() { return estItineraireValide(); }


    public void abonner(ExpeditionObserver o) { observers.add(Objects.requireNonNull(o)); }
    public void desabonner(ExpeditionObserver o) { observers.remove(o); }

    public Colis getColis() { return colis; }
    public String getEtatNom() { return etat.getNom(); }
    public List<TronconComposant> getItineraire() { return Collections.unmodifiableList(itineraire); }
}
