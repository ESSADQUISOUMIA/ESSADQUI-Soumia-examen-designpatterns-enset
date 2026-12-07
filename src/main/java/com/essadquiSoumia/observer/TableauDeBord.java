package com.essadquiSoumia.observer;

import com.essadquiSoumia.model.Expedition;
import java.util.ArrayList;
import java.util.List;

public class TableauDeBord implements ExpeditionObserver {
    private final List<String> messages = new ArrayList<>();

    @Override public void mettreAJour(Expedition e, String ancien, String nouveau) {
        String m = "[TableauDeBord] " + e.getColis().getReference() + " : " + ancien + " -> " + nouveau;
        messages.add(m);
        System.out.println(m);
    }
    public List<String> getMessages() { return messages; }
}
