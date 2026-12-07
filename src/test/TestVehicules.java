package test;
import interfaces.Maintenable;
import java.util.Scanner;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/**
 * Classe de test des véhicules.
 */
public class TestVehicules {

    /**
     * Constructeur privé : classe de test uniquement.
     */
    private TestVehicules() {
    }

    /**
     * Lance les tests des véhicules.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args){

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
        // tableau des vehicules
        Vehicule[] flotte = {
            new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
            new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
            new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200.0),
            new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, new String[]{"WiFi", "Bar"})
        };
        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                System.out.println("Necessite entretien : " + m.necessiteEntretien());
            }
        }
        // compteur
        System.out.println("Nombre de vehicules crees : " + Vehicule.getCompteurVehicules());

        //Etape 3
        Voiture vo = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        System.out.println(vo);

        sc.close();

    }
}