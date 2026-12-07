package location;

import clients.Client;
import java.util.Objects;
import vehicules.Vehicule;

public class ContratLocation { // Classe représentant un contrat de location
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    public ContratLocation() { // Constructeur par défaut
        this.client = null;
        this.vehicule = null;
        this.dateDebut = 1;
        this.dureeJours = 1;
        this.cloture = false;
    }

    public ContratLocation(Client client, Vehicule vehicule, int dateDebut, int dureeJours) { // Constructeur d'initialisation
        this.client = client;
        this.vehicule = vehicule;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        if (this.vehicule != null) {
            this.vehicule.reserver(client, dureeJours);
        }
    }

    public ContratLocation(ContratLocation c) { // Constructeur de copie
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

    public Client getClient() {
        return client;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public boolean isCloture() {
        return cloture;
    }

    // Calcule le montant total avec la remise du client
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

    // Clôture le contrat et libère le véhicule
    public void cloturerContrat() {
        this.cloture = true;
        if (vehicule != null) {
            vehicule.libererReservation();
        }
    }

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

    @Override
    public int hashCode() {
        return Objects.hash(client, vehicule, dateDebut);
    }
}