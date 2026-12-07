package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import java.util.Scanner;
import location.AgenceLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/**
 * Programme principal de l'agence avec menu console.
 */
public class MenuPrincipal {

    /**
     * Constructeur privé : la classe ne sert qu'à lancer le programme.
     */
    private MenuPrincipal() {
    }

    /**
     * Point d'entrée du programme : crée les données de démonstration puis affiche le menu.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AgenceLocation agence = new AgenceLocation(50, 50, 100);

        // 1. Creation des clients de demonstration
        Client c1 = new Entreprise("Du Fourneau", "Jules", "PERMIS-01", "0614253647", 2003, "L'Eau Noire", "91283746500019");
        Client c2 = new Particulier("Farello", "Farel", "PERMIS-02", "0682736455", 2001, true);
        Client c3 = new Particulier("Mercer", "Sean", "PERMIS-03", "0649586712", 2002, false);

        agence.ajouterClient(c1);
        agence.ajouterClient(c2);
        agence.ajouterClient(c3);

        // 2. Creation des vehicules de demonstration
        String[] optionsBatmobile = {"Mode Furtif", "Vitres Teintees", "WiFi"};

        Voiture v1 = new Voiture("DM-088-MC", "delorean", "ak47", 95.0, 2, "Essence", false);
        Moto v2 = new Moto("AK-209-TY", "Yamaha", "V-Max Akira", 55.0, 1200);
        Utilitaire v3 = new Utilitaire("VN-404-LX", "Mercedes", "Sprinter Noir", 75.0, 14.0, 1200.0);
        VehiculeLuxe v4 = new VehiculeLuxe("BM-001-GT", "Wayne Motors", "Batmobile", 450.0, 2, "Kerosene", true, true, optionsBatmobile);
        Voiture v5 = new Voiture("DB5", "JB-007-AM", "Aston Martin", 180.0, 2, "Essence", false);

        // On fait rouler l'Aston Martin plus de 10 000 km pour tester l'entretien
        v5.rouler(12500);

        agence.ajouterVehicule(v1);
        agence.ajouterVehicule(v2);
        agence.ajouterVehicule(v3);
        agence.ajouterVehicule(v4);
        agence.ajouterVehicule(v5);

        System.out.println("+----------------------------------------------------+");
        System.out.println("|            AUTOLOC PRO - GESTION AGENCE            |");
        System.out.println("+----------------------------------------------------+");
        System.out.println("Clients enregistres :");
        System.out.println("  * " + c1);
        System.out.println("  * " + c2);
        System.out.println("  * " + c3);
        System.out.println("\nFlotte initiale de l'agence :");
        agence.afficherFlotte();

        // 3. Boucle principale du menu
        int choix;
        do {
            System.out.println("\n+----------------------------------------------------+");
            System.out.println("|                   MENU PRINCIPAL                   |");
            System.out.println("+----------------------------------------------------+");
            System.out.println("|  1. Ajouter un vehicule                            |");
            System.out.println("|  2. Ajouter un client                              |");
            System.out.println("|  3. Louer un vehicule                              |");
            System.out.println("|  4. Retourner un vehicule                          |");
            System.out.println("|  5. Afficher la flotte complete                    |");
            System.out.println("|  6. Afficher les vehicules disponibles             |");
            System.out.println("|  7. Afficher les vehicules a entretenir            |");
            System.out.println("|  8. Effectuer l'entretien d'un vehicule            |");
            System.out.println("|  9. Afficher les statistiques de l'agence          |");
            System.out.println("| 10. Afficher le catalogue par categorie            |");
            System.out.println("|  0. Quitter                                        |");
            System.out.println("+----------------------------------------------------+");
            System.out.print("Votre choix : ");

            // Verification que l'utilisateur tape bien un nombre entier
            while (!sc.hasNextInt()) {
                System.out.println("Erreur : veuillez entrer un numero valide.");
                sc.next();
                System.out.print("Votre choix : ");
            }
            choix = sc.nextInt();
            sc.nextLine(); // vide le retour a la ligne

            switch (choix) {
                case 1:
                    System.out.println("\n--- AJOUTER UN VEHICULE ---");
                    System.out.println("1. Voiture | 2. Moto | 3. Utilitaire | 4. Vehicule de luxe");
                    System.out.print("Categorie : ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Erreur : tapez 1, 2, 3 ou 4.");
                        sc.next();
                    }
                    int typeV = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Immatriculation : ");
                    String immat = sc.nextLine();
                    System.out.print("Marque : ");
                    String marque = sc.nextLine();
                    System.out.print("Modele : ");
                    String modele = sc.nextLine();
                    System.out.print("Tarif journalier (EUR) : ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Erreur : tapez un prix valide.");
                        sc.next();
                    }
                    double tarif = sc.nextDouble();
                    sc.nextLine();

                    if (typeV == 1) {
                        System.out.print("Nombre de places : ");
                        while (!sc.hasNextInt()) {
                            sc.next();
                        }
                        int places = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Carburant : ");
                        String carburant = sc.nextLine();

                        System.out.print("Boite automatique ? (1 = Oui, 2 = Non) : ");
                        while (!sc.hasNextInt()) {
                            sc.next();
                        }
                        int repAuto = sc.nextInt();
                        sc.nextLine();

                        boolean auto = false;
                        if (repAuto == 1) {
                            auto = true;
                        }

                        Voiture nouvelleVoiture = new Voiture(immat, marque, modele, tarif, places, carburant, auto);
                        boolean ajoutVoiture = agence.ajouterVehicule(nouvelleVoiture);
                        if (ajoutVoiture) {
                            System.out.println("Voiture ajoutee avec succes.");
                        }

                    } else if (typeV == 2) {
                        System.out.print("Cylindree (en cm3) : ");
                        while (!sc.hasNextInt()) {
                            sc.next();
                        }
                        int cylindree = sc.nextInt();
                        sc.nextLine();

                        Moto nouvelleMoto = new Moto(immat, marque, modele, tarif, cylindree);
                        boolean ajoutMoto = agence.ajouterVehicule(nouvelleMoto);
                        if (ajoutMoto) {
                            System.out.println("Moto ajoutee avec succes.");
                        }

                    } else if (typeV == 3) {
                        System.out.print("Volume utile (en m3) : ");
                        while (!sc.hasNextDouble()) {
                            sc.next();
                        }
                        double volume = sc.nextDouble();

                        System.out.print("Capacite de charge (en kg) : ");
                        while (!sc.hasNextDouble()) {
                            sc.next();
                        }
                        double capacite = sc.nextDouble();
                        sc.nextLine();

                        Utilitaire nouvelUtilitaire = new Utilitaire(immat, marque, modele, tarif, volume, capacite);
                        boolean ajoutUtilitaire = agence.ajouterVehicule(nouvelUtilitaire);
                        if (ajoutUtilitaire) {
                            System.out.println("Utilitaire ajoute avec succes.");
                        }

                    } else if (typeV == 4) {
                        System.out.print("Nombre de places : ");
                        while (!sc.hasNextInt()) {
                            sc.next();
                        }
                        int places = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Carburant : ");
                        String carburant = sc.nextLine();

                        System.out.print("Chauffeur inclus ? (1 = Oui, 2 = Non) : ");
                        while (!sc.hasNextInt()) {
                            sc.next();
                        }
                        int repChauffeur = sc.nextInt();
                        sc.nextLine();

                        boolean chauffeur = false;
                        if (repChauffeur == 1) {
                            chauffeur = true;
                        }

                        String[] options = {"Sellerie Cuir", "Vitres Teintees", "WiFi"};
                        VehiculeLuxe nouveauLuxe = new VehiculeLuxe(immat, marque, modele, tarif, places, carburant, true, chauffeur, options);
                        boolean ajoutLuxe = agence.ajouterVehicule(nouveauLuxe);
                        if (ajoutLuxe) {
                            System.out.println("Vehicule de luxe ajoute avec succes.");
                        }

                    } else {
                        System.out.println("Categorie inconnue.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- AJOUTER UN CLIENT ---");
                    System.out.println("1. Particulier | 2. Entreprise");
                    System.out.print("Type de client : ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Erreur : tapez 1 ou 2.");
                        sc.next();
                    }
                    int typeC = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prenom : ");
                    String prenom = sc.nextLine();
                    System.out.print("Numero de permis : ");
                    String permis = sc.nextLine();
                    System.out.print("Telephone : ");
                    String tel = sc.nextLine();
                    System.out.print("Annee de naissance : ");
                    while (!sc.hasNextInt()) {
                        sc.next();
                    }
                    int annee = sc.nextInt();
                    sc.nextLine();

                    if (typeC == 2) {
                        System.out.print("Raison sociale : ");
                        String raison = sc.nextLine();
                        System.out.print("SIRET : ");
                        String siret = sc.nextLine();

                        Entreprise nouvelleEntreprise = new Entreprise(nom, prenom, permis, tel, annee, raison, siret);
                        boolean ajoutEnt = agence.ajouterClient(nouvelleEntreprise);
                        if (ajoutEnt) {
                            System.out.println("Client entreprise ajoute avec succes.");
                        }
                    } else {
                        System.out.print("Assure depuis plus d'un an ? (1 = Oui, 2 = Non) : ");
                        while (!sc.hasNextInt()) {
                            sc.next();
                        }
                        int repAssure = sc.nextInt();
                        sc.nextLine();

                        boolean assureUnAn = false;
                        if (repAssure == 1) {
                            assureUnAn = true;
                        }

                        Particulier nouveauParticulier = new Particulier(nom, prenom, permis, tel, annee, assureUnAn);
                        boolean ajoutPart = agence.ajouterClient(nouveauParticulier);
                        if (ajoutPart) {
                            System.out.println("Client particulier ajoute avec succes.");
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- LOUER UN VEHICULE ---");
                    System.out.print("Numero de permis du client : ");
                    String permisLouer = sc.nextLine();
                    Client clientTrouve = agence.rechercherClientParPermis(permisLouer);

                    System.out.print("Immatriculation du vehicule : ");
                    String immatLouer = sc.nextLine();
                    Vehicule vehiculeTrouve = agence.rechercherParImmatriculation(immatLouer);

                    System.out.print("Jour de debut (1 a 365) : ");
                    while (!sc.hasNextInt()) {
                        sc.next();
                    }
                    int dateDebut = sc.nextInt();

                    System.out.print("Duree (en jours) : ");
                    while (!sc.hasNextInt()) {
                        sc.next();
                    }
                    int duree = sc.nextInt();
                    sc.nextLine();

                    agence.louerVehicule(clientTrouve, vehiculeTrouve, dateDebut, duree);
                    break;

                case 4:
                    System.out.println("\n--- RETOURNER UN VEHICULE ---");
                    System.out.print("Immatriculation du vehicule : ");
                    String immatRetour = sc.nextLine();
                    agence.retournerVehicule(immatRetour);
                    break;

                case 5:
                    System.out.println("\n--- FLOTTE COMPLETE ---");
                    agence.afficherFlotte();
                    break;

                case 6:
                    System.out.println("\n--- VEHICULES DISPONIBLES ---");
                    agence.afficherVehiculesDisponibles();
                    break;

                case 7:
                    System.out.println("\n--- VEHICULES A ENTRETENIR ---");
                    agence.afficherVehiculesAEntretenir();
                    break;

                case 8:
                    System.out.println("\n--- EFFECTUER UN ENTRETIEN ---");
                    System.out.print("Immatriculation du vehicule : ");
                    String immatEntretien = sc.nextLine();
                    agence.effectuerEntretien(immatEntretien);
                    break;

                case 9:
                    System.out.println("\n--- STATISTIQUES DE L'AGENCE ---");
                    agence.afficherStatistiques();
                    break;

                case 10:
                    System.out.println("\n--- CATALOGUE PAR CATEGORIE ---");
                    agence.afficherCatalogueParCategorie();
                    break;

                case 0:
                    System.out.println("Fermeture d'AutoLoc Pro. Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
                    break;
            }

        } while (choix != 0);

        sc.close();
    }
}