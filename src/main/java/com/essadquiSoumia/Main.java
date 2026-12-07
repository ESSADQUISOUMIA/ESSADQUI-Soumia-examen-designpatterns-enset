
package com.essadquiSoumia;

import com.essadquiSoumia.factory.TransportFactory;
import com.essadquiSoumia.factory.TransportStandardFactory;
import com.essadquiSoumia.factory.TransportExpressFactory;
import com.essadquiSoumia.Adapter.AncienCalculateurAdapter;
import com.essadquiSoumia.decorator.*;
import com.essadquiSoumia.model.*;
import com.essadquiSoumia.observer.*;
import com.essadquiSoumia.security.*;
import com.essadquiSoumia.strategy.TarifExpress;

public class Main {

    public static void main(String[] args) {

        Site casa = new Site("CAS", "Casablanca", TypeSite.DEPOT);
        Site rabat = new Site("RAB", "Rabat", TypeSite.CENTRE_TRI);
        Site kenitra = new Site("KEN", "Kenitra", TypeSite.POINT_RELAIS);

        Expedition exp = new Expedition(new Colis("COL-001", 10));

        TableauDeBord tdb = new TableauDeBord();
        ServiceInfoClient sic = new ServiceInfoClient();

        exp.abonner(tdb);
        exp.abonner(sic);

        // Factory Method : création des factories
        TransportFactory standardFactory = new TransportStandardFactory();
        TransportFactory expressFactory = new TransportExpressFactory();

        // Création des tronçons via Factory Method
        Troncon t1 = standardFactory.creerTroncon(casa, rabat, 90);

        TronconComposant t2 = new OptionManutention(
                new OptionSuivi(
                        expressFactory.creerTroncon(rabat, kenitra, 45)
                )
        );

        exp.ajouterTroncon(t1);
        exp.ajouterTroncon(t2);

        System.out.println("Cout (standard + options) = "
                + exp.estimerCout() + " DH");

        t1.setPolitique(new TarifExpress());

        System.out.println("Cout (t1 express) = "
                + exp.estimerCout() + " DH");

        t1.setPolitique(new AncienCalculateurAdapter());

        System.out.println("Cout (t1 ancien calc.) = "
                + exp.estimerCout() + " DH");

        SecurityContext.setUtilisateur(
                new Utilisateur("client1", Role.CLIENT)
        );

        try {
            exp.expedier();
        } catch (RuntimeException e) {
            System.out.println("REFUSE : " + e.getMessage());
        }

        System.out.println("Etat : " + exp.getEtatNom());

        SecurityContext.setUtilisateur(
                new Utilisateur("agent1", Role.AGENT)
        );

        exp.expedier();

        try {
            exp.ajouterTroncon(t1);
        } catch (RuntimeException e) {
            System.out.println("REFUSE : " + e.getMessage());
        }

        exp.desabonner(sic);
        exp.confirmerLivraison();

        System.out.println("Etat final : " + exp.getEtatNom());
    }
}
