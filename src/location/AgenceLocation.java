package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

public class AgenceLocation { // Classe centrale de gestion de l'agence
    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    public AgenceLocation(int capV, int capC, int capCo) { // Constructeur d'initialisation
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    // Recherche un véhicule par son immatriculation
    public Vehicule rechercherParImmatriculation(String immat) {
        if (immat == null) {
            return null;
        }
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i].getImmatriculation().equalsIgnoreCase(immat)) {
                return flotte[i];
            }
        }
        return null;
    }

    // Recherche un client par son numéro de permis
    public Client rechercherClientParPermis(String numeroPermis) {
        if (numeroPermis == null) {
            return null;
        }
        for (int i = 0; i < nbClients; i = i + 1) {
            if (clients[i].getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                return clients[i];
            }
        }
        return null;
    }

    // Ajoute un véhicule si la flotte n'est pas pleine et sans doublon
    public boolean ajouterVehicule(Vehicule v) {
        if (v == null) {
            return false;
        }
        if (nbVehicules >= flotte.length) {
            System.out.println("La flotte est pleine.");
            return false;
        }
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i].equals(v)) {
                System.out.println("Doublon : ce vehicule existe deja.");
                return false;
            }
        }
        flotte[nbVehicules] = v;
        nbVehicules = nbVehicules + 1;
        return true;
    }

    // Ajoute un client si le tableau n'est pas plein et sans doublon
    public boolean ajouterClient(Client c) {
        if (c == null) {
            return false;
        }
        if (nbClients >= clients.length) {
            System.out.println("La liste des clients est pleine.");
            return false;
        }
        for (int i = 0; i < nbClients; i = i + 1) {
            if (clients[i].equals(c)) {
                System.out.println("Doublon : ce client existe deja.");
                return false;
            }
        }
        clients[nbClients] = c;
        nbClients = nbClients + 1;
        return true;
    }

    // Loue un véhicule disponible à un client
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree) {
        if (c == null) {
            System.out.println("Client introuvable.");
            return null;
        }
        if (v == null) {
            System.out.println("Vehicule introuvable.");
            return null;
        }
        if (!v.estDisponiblePourReservation()) {
            System.out.println("Location refusee : le vehicule n'est pas disponible.");
            return null;
        }
        if (nbContrats >= contrats.length) {
            System.out.println("Nombre maximum de contrats atteint.");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats] = contrat;
        nbContrats = nbContrats + 1;
        System.out.println("Contrat cree : " + contrat);
        return contrat;
    }

    // Retourne un véhicule et clôture son contrat en cours
    public boolean retournerVehicule(String immat) {
        for (int i = 0; i < nbContrats; i = i + 1) {
            ContratLocation contrat = contrats[i];
            if (!contrat.isCloture()) {
                if (contrat.getVehicule() != null) {
                    if (contrat.getVehicule().getImmatriculation().equalsIgnoreCase(immat)) {
                        contrat.cloturerContrat();
                        System.out.println("Vehicule retourne et contrat cloture.");
                        return true;
                    }
                }
            }
        }
        System.out.println("Aucun contrat en cours trouve pour ce vehicule.");
        return false;
    }

    // Affiche toute la flotte
    public void afficherFlotte() {
        for (int i = 0; i < nbVehicules; i = i + 1) {
            System.out.println(flotte[i]);
        }
    }

    // Affiche uniquement les véhicules disponibles
    public void afficherVehiculesDisponibles() {
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i].estDisponiblePourReservation()) {
                System.out.println(flotte[i]);
            }
        }
    }

    // Affiche les véhicules qui nécessitent un entretien
    public void afficherVehiculesAEntretenir() {
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];
                if (m.necessiteEntretien()) {
                    System.out.println(flotte[i]);
                }
            }
        }
    }

    // Effectue l'entretien d'un véhicule
    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v != null) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                m.effectuerEntretien();
                return true;
            }
        }
        System.out.println("Entretien impossible pour ce vehicule.");
        return false;
    }

    // Compte les véhicules par catégorie
    public void compterVehiculesParCategorie() {
        int nbLuxe = 0;
        int nbVoitures = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;

        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i] instanceof VehiculeLuxe) {
                nbLuxe = nbLuxe + 1;
            } else if (flotte[i] instanceof Voiture) {
                nbVoitures = nbVoitures + 1;
            } else if (flotte[i] instanceof Moto) {
                nbMotos = nbMotos + 1;
            } else if (flotte[i] instanceof Utilitaire) {
                nbUtilitaires = nbUtilitaires + 1;
            }
        }
        System.out.println("Voitures : " + nbVoitures + ", Luxe : " + nbLuxe
                + ", Motos : " + nbMotos + ", Utilitaires : " + nbUtilitaires);
    }

    // Affiche le catalogue regroupé par catégorie
    public void afficherCatalogueParCategorie() {
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i] instanceof Voiture) {
                if (!(flotte[i] instanceof VehiculeLuxe)) {
                    System.out.println(flotte[i].getCategorie() + " -> " + flotte[i]);
                }
            }
        }
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i] instanceof VehiculeLuxe) {
                System.out.println(flotte[i].getCategorie() + " -> " + flotte[i]);
            }
        }
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i] instanceof Moto) {
                System.out.println(flotte[i].getCategorie() + " -> " + flotte[i]);
            }
        }
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i] instanceof Utilitaire) {
                System.out.println(flotte[i].getCategorie() + " -> " + flotte[i]);
            }
        }
    }

    // Affiche les contrats d'un client donné
    public void afficherHistoriqueClient(String numeroPermis) {
        for (int i = 0; i < nbContrats; i = i + 1) {
            if (contrats[i].getClient() != null) {
                if (contrats[i].getClient().getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                    System.out.println(contrats[i]);
                }
            }
        }
    }

    // Affiche le chiffre d'affaires, le taux d'occupation et les véhicules à réviser
    public void afficherStatistiques() {
        double ca = 0.0;
        int nbLoues = 0;
        int nbAReviser = 0;

        for (int i = 0; i < nbContrats; i = i + 1) {
            if (contrats[i].isCloture()) {
                ca = ca + contrats[i].calculerMontantTotal();
            }
        }

        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                nbLoues = nbLoues + 1;
            }
            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];
                if (m.necessiteEntretien()) {
                    nbAReviser = nbAReviser + 1;
                }
            }
        }

        double tauxOccupation = 0.0;
        if (nbVehicules > 0) {
            tauxOccupation = ((double) nbLoues / nbVehicules) * 100.0;
        }
        System.out.printf("CA : %.2f %s | Taux d'occupation : %.1f%% | Vehicules a reviser : %d%n",
                ca, Vehicule.DEVISE, tauxOccupation, nbAReviser);
    }
}