package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/**
 * Classe centrale de gestion de l'agence : flotte, clients et contrats.
 */
public class AgenceLocation {
    /** Tableau des véhicules de l'agence. */
    private Vehicule[] flotte;
    /** Tableau des clients de l'agence. */
    private Client[] clients;
    /** Tableau des contrats de location. */
    private ContratLocation[] contrats;
    /** Nombre de véhicules dans la flotte. */
    private int nbVehicules;
    /** Nombre de clients enregistrés. */
    private int nbClients;
    /** Nombre de contrats créés. */
    private int nbContrats;

    /**
     * Constructeur d'initialisation : crée les tableaux avec leur capacité maximale.
     *
     * @param capV le nombre maximum de véhicules
     * @param capC le nombre maximum de clients
     * @param capCo le nombre maximum de contrats
     */
    public AgenceLocation(int capV, int capC, int capCo) {
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    /**
     * Recherche un véhicule par son immatriculation.
     *
     * @param immat l'immatriculation recherchée
     * @return le véhicule trouvé, ou null s'il n'existe pas
     */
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

    /**
     * Recherche un client par son numéro de permis.
     *
     * @param numeroPermis le numéro de permis recherché
     * @return le client trouvé, ou null s'il n'existe pas
     */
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

    /**
     * Ajoute un véhicule si la flotte n'est pas pleine et s'il n'existe pas déjà.
     *
     * @param v le véhicule à ajouter
     * @return true si le véhicule a été ajouté
     */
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

    /**
     * Ajoute un client si le tableau n'est pas plein et s'il n'existe pas déjà.
     *
     * @param c le client à ajouter
     * @return true si le client a été ajouté
     */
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

    /**
     * Loue un véhicule à un client. La location est refusée si le véhicule n'est pas disponible.
     *
     * @param c le client qui loue
     * @param v le véhicule à louer
     * @param dateDebut le jour de début de la location (1 à 365)
     * @param duree la durée de la location en jours
     * @return le contrat créé, ou null si la location est refusée
     */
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

    /**
     * Retourne un véhicule et clôture son contrat en cours.
     *
     * @param immat l'immatriculation du véhicule rendu
     * @return true si un contrat en cours a été clôturé
     */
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

    /**
     * Affiche tous les véhicules de la flotte.
     */
    public void afficherFlotte() {
        for (int i = 0; i < nbVehicules; i = i + 1) {
            System.out.println(flotte[i]);
        }
    }

    /**
     * Affiche uniquement les véhicules disponibles.
     */
    public void afficherVehiculesDisponibles() {
        for (int i = 0; i < nbVehicules; i = i + 1) {
            if (flotte[i].estDisponiblePourReservation()) {
                System.out.println(flotte[i]);
            }
        }
    }

    /**
     * Affiche les véhicules qui nécessitent un entretien.
     */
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

    /**
     * Effectue l'entretien d'un véhicule s'il est Maintenable.
     *
     * @param immat l'immatriculation du véhicule
     * @return true si l'entretien a été effectué
     */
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

    /**
     * Compte et affiche le nombre de véhicules de chaque catégorie.
     */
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

    /**
     * Affiche le catalogue des véhicules regroupés par catégorie.
     */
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

    /**
     * Affiche tous les contrats d'un client.
     *
     * @param numeroPermis le numéro de permis du client
     */
    public void afficherHistoriqueClient(String numeroPermis) {
        for (int i = 0; i < nbContrats; i = i + 1) {
            if (contrats[i].getClient() != null) {
                if (contrats[i].getClient().getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                    System.out.println(contrats[i]);
                }
            }
        }
    }

    /**
     * Affiche le chiffre d'affaires, le taux d'occupation et le nombre de véhicules à réviser.
     */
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