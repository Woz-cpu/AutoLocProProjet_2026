package test;
import java.util.Scanner;
import vehicules.Vehicule;
import vehicules.Voiture;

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

        sc.close();

    }

    
}
