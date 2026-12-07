package test;
import java.util.Scanner;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

public class TestVehicules {
    public static void main(String[] args){

        Vehicule v1 = new Vehicule();
        v1.afficherInfos();

        Scanner sc = new Scanner(System.in);

        System.out.print("Immatriculation :");
        String immatriculation = sc.nextLine();
        System.out.print("Marque :");
        String marque = sc.nextLine();
        System.out.print("Modele :");
        String modele = sc.nextLine();
        
        Vehicule v2 = new Vehicule(immatriculation, marque, modele, 35.0);
        v2.afficherInfos();

        System.out.println(v2);

        Vehicule v3 = new Vehicule(v2);
        v3.afficherInfos();

        //Test méthode
        System.out.print("Avant trajet : ");
        v2.afficherInfos();
        v2.rouler(250);
        System.out.print("Apres 250 km : ");
        v2.afficherInfos();

        // Etape 2 Test et equals
        Vehicule v4 = new Vehicule("ZZ-999-ZZ", "Peugeot", "208", 40.0);
        Vehicule v5 = new Vehicule("ZZ-999-ZZ", "Peugeot", "208", 40.0);

        System.out.println("v4 == v5 : " + (v4 == v5));
        System.out.println("v4.equals(v5) : " + v4.equals(v5));
        // tableau des 3 vehicules
        Vehicule[] flotte = {
            new Vehicule("AA-111-BB", "Peugeot", "308", 45.0),
            new Vehicule("AA-222-BB", "Citroen", "C3", 30.0),
            new Vehicule("AA-333-BB", "Toyota", "Yaris",38.0)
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

        sc.close();

    }

    
}
