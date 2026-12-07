package test;
import java.util.Scanner;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

public class TestVehicules {
    public static void main(String[] args){

        // Vehicule est abstraite : new Vehicule() ne compile plus, on utilise des Voiture
        Voiture v1 = new Voiture();
        v1.afficherInfos();

        Scanner sc = new Scanner(System.in);

        System.out.print("Immatriculation :");
        String immatriculation = sc.nextLine();
        System.out.print("Marque :");
        String marque = sc.nextLine();
        System.out.print("Modele :");
        String modele = sc.nextLine();
        
        Voiture v2 = new Voiture(immatriculation, marque, modele, 35.0, 5, "Essence", false);
        v2.afficherInfos();

        System.out.println(v2);

        Voiture v3 = new Voiture(v2);
        v3.afficherInfos();

        //Test méthode
        System.out.print("Avant trajet : ");
        v2.afficherInfos();
        v2.rouler(250);
        System.out.print("Apres 250 km : ");
        v2.afficherInfos();

        // Etape 2 Test et equals
        Voiture v4 = new Voiture("ZZ-999-ZZ", "Peugeot", "208", 40.0, 5, "Essence", false);
        Voiture v5 = new Voiture("ZZ-999-ZZ", "Peugeot", "208", 40.0, 5, "Essence", false);

        System.out.println("v4 == v5 : " + (v4 == v5));
        System.out.println("v4.equals(v5) : " + v4.equals(v5));
        // tableau des 3 vehicules
        Vehicule[] flotte = {
            new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
            new Voiture("AA-222-BB", "Citroen", "C3", 30.0, 5, "Diesel", false),
            new Voiture("AA-333-BB", "Toyota", "Yaris", 38.0, 5, "Hybride", true)
        };
        for (Vehicule v : flotte) {
            System.out.println(v);
        }
        // compteur
        System.out.println("Nombre de vehicules crees : " + Vehicule.getCompteurVehicules());

        //Etape 3
        Voiture vo = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        System.out.println(vo);

        // tableau polymorphe avec une instance de chaque sous-classe
        Vehicule[] flottePoly = {
            new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
            new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
            new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
            new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"})
        };
        for (Vehicule v : flottePoly) {
            System.out.println(v); // toString de la vraie classe de l'objet
            if (v instanceof Moto) {
                Moto m = (Moto) v; // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
            if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v; // downcast explicite
                System.out.println("Peut transporter 1000 kg : " + u.peutTransporter(1000));
            }
        }

        //Etape 4
        // tarif et categorie de chaque vehicule pour 7 jours
        for (Vehicule v : flottePoly) {
            System.out.println(v.getCategorie() + " " + v.getImmatriculation() + " : 7 jours = " + v.calculerTarifLocation(7) + " " + Vehicule.DEVISE);
        }

        sc.close();

    }

    
}
