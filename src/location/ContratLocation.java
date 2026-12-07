package location;

import clients.Client;
import java.util.Objects;
import vehicules.Vehicule;

/**
 * Classe représentant un contrat de location entre un client et un véhicule.
 */
public class ContratLocation {
    /** Client qui loue le véhicule. */
    private Client client;
    /** Véhicule loué. */
    private Vehicule vehicule;
    /** Jour de début de la location (1 à 365). */
    private int dateDebut;
    /** Durée de la location en jours. */
    private int dureeJours;
    /** Indique si le contrat est clôturé. */
    private boolean cloture;

    /**
     * Constructeur par défaut : contrat sans client ni véhicule.
     */
    public ContratLocation() {
        this.client = null;
        this.vehicule = null;
        this.dateDebut = 1;
        this.dureeJours = 1;
        this.cloture = false;
    }

    /**
     * Constructeur d'initialisation : crée le contrat et réserve le véhicule.
     * La disponibilité du véhicule doit être vérifiée avant par l'agence.
     *
     * @param client le client qui loue
     * @param vehicule le véhicule loué
     * @param dateDebut le jour de début de la location (1 à 365)
     * @param dureeJours la durée de la location en jours
     */
    public ContratLocation(Client client, Vehicule vehicule, int dateDebut, int dureeJours) {
        this.client = client;
        this.vehicule = vehicule;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        if (this.vehicule != null) {
            this.vehicule.reserver(client, dureeJours);
        }
    }

    /**
     * Constructeur de copie.
     *
     * @param c le contrat à copier
     */
    public ContratLocation(ContratLocation c) {
        if (c != null) {
            this.client = c.client;
            this.vehicule = c.vehicule;
            this.dateDebut = c.dateDebut;
            this.dureeJours = c.dureeJours;
            this.cloture = c.cloture;
        } else {
            this.client = null;
            this.vehicule = null;
            this.dateDebut = 1;
            this.dureeJours = 1;
            this.cloture = false;
        }
    }

    /**
     * Retourne le client du contrat.
     *
     * @return le client
     */
    public Client getClient() {
        return client;
    }

    /**
     * Retourne le véhicule loué.
     *
     * @return le véhicule
     */
    public Vehicule getVehicule() {
        return vehicule;
    }

    /**
     * Retourne le jour de début de la location.
     *
     * @return le jour de début (1 à 365)
     */
    public int getDateDebut() {
        return dateDebut;
    }

    /**
     * Retourne la durée de la location.
     *
     * @return la durée en jours
     */
    public int getDureeJours() {
        return dureeJours;
    }

    /**
     * Indique si le contrat est clôturé.
     *
     * @return true si le contrat est clôturé
     */
    public boolean isCloture() {
        return cloture;
    }

    /**
     * Calcule le montant total : tarif de location x (1 - remise du client).
     *
     * @return le montant total en euros
     */
    public double calculerMontantTotal() {
        if (vehicule == null) {
            return 0.0;
        }
        double tarif = vehicule.calculerTarifLocation(dureeJours);
        double remise = 0.0;
        if (client != null) {
            remise = client.calculerRemise();
        }
        return tarif * (1.0 - remise);
    }

    /**
     * Clôture le contrat et libère le véhicule.
     */
    public void cloturerContrat() {
        this.cloture = true;
        if (vehicule != null) {
            vehicule.libererReservation();
        }
    }

    /**
     * Retourne une description du contrat.
     *
     * @return le texte décrivant le contrat
     */
    @Override
    public String toString() {
        String permis = "N/A";
        if (client != null) {
            permis = client.getNumeroPermis();
        }

        String immat = "N/A";
        if (vehicule != null) {
            immat = vehicule.getImmatriculation();
        }

        return String.format("Contrat[client=%s, vehicule=%s, debut=%d, duree=%d, total=%.2f %s, cloture=%b]",
                permis, immat, dateDebut, dureeJours, calculerMontantTotal(), Vehicule.DEVISE, cloture);
    }

    /**
     * Deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début.
     *
     * @param obj l'objet à comparer
     * @return true si les deux contrats sont égaux
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        ContratLocation autre = (ContratLocation) obj;
        if (this.dateDebut != autre.dateDebut) {
            return false;
        }
        if (this.client == null) {
            if (autre.client != null) {
                return false;
            }
        } else if (!this.client.equals(autre.client)) {
            return false;
        }
        if (this.vehicule == null) {
            if (autre.vehicule != null) {
                return false;
            }
        } else if (!this.vehicule.equals(autre.vehicule)) {
            return false;
        }
        return true;
    }

    /**
     * Calcule le hashCode à partir du client, du véhicule et de la date de début, comme equals().
     *
     * @return le hashCode du contrat
     */
    @Override
    public int hashCode() {
        return Objects.hash(client, vehicule, dateDebut);
    }
}