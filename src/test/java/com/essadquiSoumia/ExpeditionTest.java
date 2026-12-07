package com.essadquiSoumia;

import com.essadquiSoumia.adapter.*;
import com.essadquiSoumia.aspect.JournalisationAspect;
import com.essadquiSoumia.decorator.*;
import com.essadquiSoumia.model.*;
import com.essadquiSoumia.observer.*;
import com.essadquiSoumia.security.*;
import com.essadquiSoumia.state.OperationInterditeException;
import com.essadquiSoumia.strategy.*;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class ExpeditionTest {
    Site casa = new Site("CAS", "Casablanca", TypeSite.DEPOT);
    Site rabat = new Site("RAB", "Rabat", TypeSite.CENTRE_TRI);
    Site kenitra = new Site("KEN", "Kenitra", TypeSite.POINT_RELAIS);
    Expedition exp;

    @BeforeEach void init() {
        exp = new Expedition(new Colis("C1", 10));
        SecurityContext.setUtilisateur(new Utilisateur("agent", Role.AGENT));
        JournalisationAspect.vider();
    }
    @AfterEach void clean() { SecurityContext.clear(); }

    void itineraire() {
        exp.ajouterTroncon(new Troncon(casa, rabat, 90));
        exp.ajouterTroncon(new Troncon(rabat, kenitra, 45));
    }

    @Test void tarifs() {
        assertEquals(27.2, new TarifStandard().calculer(10, 90), 1e-9);
        assertEquals(10 + 10.8 + 20, new TarifExpress().calculer(10, 90), 1e-9);
    }
    @Test void coutStandard() { itineraire(); assertEquals(50.8, exp.estimerCout(), 1e-9); }

    @Test void remplacementPolitique() {
        Troncon t = new Troncon(casa, rabat, 90);
        exp.ajouterTroncon(t);
        t.setPolitique(new TarifExpress());
        assertEquals(40.8, exp.estimerCout(), 1e-9);
    }
    @Test void adapter() {
        AncienCalculateur a = new AncienCalculateur();
        double attendu = a.prixCentimes(10000, 90) / 100.0;
        assertEquals(attendu, new AncienCalculateurAdapter(a).calculer(10, 90), 1e-9);
        assertEquals(a.prixCentimes(1235, 5) / 100.0, new AncienCalculateurAdapter(a).calculer(1.2346, 5), 1e-9);
    }
    @Test void optionsCumulables() {
        exp.ajouterTroncon(new OptionManutention(new OptionSuivi(new Troncon(casa, rabat, 90))));
        assertEquals(27.2 + 3 + 7, exp.estimerCout(), 1e-9);
    }
    @Test void decorateurRespecteValidation() {
        exp.ajouterTroncon(new OptionSuivi(new Troncon(casa, rabat, 90)));
        assertThrows(IllegalArgumentException.class, () -> exp.ajouterTroncon(new Troncon(casa, kenitra, 10)));
    }
    @Test void estimationIndisponibleSansItineraire() {
        assertThrows(IllegalStateException.class, () -> exp.estimerCout());
    }
    @Test void donneesInvalides() {
        assertThrows(IllegalArgumentException.class, () -> new Colis("X", 0));
        assertThrows(IllegalArgumentException.class, () -> new Troncon(casa, rabat, -5));
    }
    @Test void cycleDeVie() {
        itineraire();
        exp.expedier();
        assertEquals("En transit", exp.getEtatNom());
        exp.confirmerLivraison();
        assertEquals("Livree", exp.getEtatNom());
    }
    @Test void transitionsInterditesEtEtatInchange() {
        itineraire();
        assertThrows(OperationInterditeException.class, () -> exp.confirmerLivraison());
        assertEquals("Preparation", exp.getEtatNom());
        exp.expedier();
        assertThrows(OperationInterditeException.class, () -> exp.ajouterTroncon(new Troncon(kenitra, casa, 5)));
        assertThrows(OperationInterditeException.class, () -> exp.expedier());
        assertEquals("En transit", exp.getEtatNom());
        assertEquals(2, exp.getItineraire().size());
    }
    @Test void expedierSansItineraireRefuse() {
        assertThrows(IllegalStateException.class, () -> exp.expedier());
        assertEquals("Preparation", exp.getEtatNom());
    }
    @Test void observerAbonnementDesabonnement() {
        itineraire();
        TableauDeBord tdb = new TableauDeBord();
        ServiceInfoClient sic = new ServiceInfoClient();
        exp.abonner(tdb); exp.abonner(sic);
        exp.expedier();
        exp.desabonner(sic);
        exp.confirmerLivraison();
        assertEquals(2, tdb.getMessages().size());
        assertEquals(1, sic.getMessages().size());
    }
    @Test void observerNonNotifieSiRefus() {
        TableauDeBord tdb = new TableauDeBord();
        exp.abonner(tdb);
        assertThrows(RuntimeException.class, () -> exp.confirmerLivraison());
        assertTrue(tdb.getMessages().isEmpty());
    }
    @Test void controleAcces() {
        itineraire();
        SecurityContext.setUtilisateur(new Utilisateur("client", Role.CLIENT));
        assertThrows(AccesRefuseException.class, () -> exp.expedier());
        assertEquals("Preparation", exp.getEtatNom());
        SecurityContext.clear();
        assertThrows(AccesRefuseException.class, () -> exp.expedier());
        SecurityContext.setUtilisateur(new Utilisateur("agent", Role.AGENT));
        exp.expedier();
        SecurityContext.setUtilisateur(new Utilisateur("client", Role.CLIENT));
        assertThrows(AccesRefuseException.class, () -> exp.confirmerLivraison());
        assertEquals("En transit", exp.getEtatNom());
    }
    @Test void journalisation() {
        itineraire();
        exp.expedier();
        assertThrows(RuntimeException.class, () -> exp.expedier());
        var j = JournalisationAspect.getJournal();
        assertTrue(j.stream().anyMatch(s -> s.contains("[SUCCES]") && s.contains("Expedition.expedier")));
        assertTrue(j.stream().anyMatch(s -> s.contains("[EXCEPTION]") && s.contains("Expedition.expedier")));
    }
}
