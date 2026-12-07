package vehicules;

import interfaces.Maintenable;

/**
 * Classe représentant un véhicule utilitaire.
 */
public class Utilitaire extends Vehicule implements Maintenable {
    /** Volume de chargement en m3. */
    private final double volumeChargement;
    /** Capacité de charge en kg. */
    private final double capaciteCharge;
    /** Kilométrage du prochain entretien. */
    private int kmProchainEntretien;

    /**
     * Constructeur d'initialisation.
     *
     * @param immat l'immatriculation
     * @param marque la marque
     * @param modele le modèle
     * @param tarif le tarif journalier
     * @param volume le volume de chargement en m3
     * @param capaciteCharge la capacité de charge en kg
     */
    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capaciteCharge) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur d'initialisation Utilitaire appele");
        this.volumeChargement = volume;
        this.capaciteCharge = capaciteCharge;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur par défaut.
     */
    public Utilitaire() {
        super();
        System.out.println("Constructeur par defaut Utilitaire appele");
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur de copie.
     *
     * @param u l'utilitaire à copier
     */
    public Utilitaire(Utilitaire u) {
        super(u);
        System.out.println("Constructeur de copie Utilitaire appele");
        if (u != null) {
            this.volumeChargement = u.volumeChargement;
            this.capaciteCharge = u.capaciteCharge;
            this.kmProchainEntretien = u.kmProchainEntretien;
        } else {
            this.volumeChargement = 0.0;
            this.capaciteCharge = 0.0;
            this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        }
    }

    /**
     * Vérifie si l'utilitaire peut transporter un certain poids.
     *
     * @param poidsKg le poids à transporter en kg
     * @return true si le poids est inférieur ou égal à la capacité de charge
     */
    public boolean peutTransporter(double poidsKg) {
        if (poidsKg <= capaciteCharge) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Fixe le kilométrage du prochain entretien.
     *
     * @param kmProchainEntretien le kilométrage du prochain entretien
     */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /**
     * Indique si l'utilitaire a besoin d'un entretien.
     *
     * @return true si le kilométrage a atteint le seuil d'entretien
     */
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    /**
     * Effectue l'entretien, planifie le suivant et remet l'utilitaire disponible.
     */
    @Override
    public void effectuerEntretien() {
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien effectue");
        this.kmProchainEntretien = this.kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    /**
     * Complète l'affichage de Vehicule avec le volume et la capacité.
     *
     * @return le texte décrivant l'utilitaire
     */
    @Override
    public String toString() {
        return super.toString() + " - " + volumeChargement + " m3 - " + capaciteCharge + " kg";
    }

    /**
     * Calcule le prix de la location : tarif x nbJours + 20 EUR de frais fixes.
     *
     * @param nbJours le nombre de jours de location
     * @return le prix de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours + 20;
    }

    /**
     * Retourne la catégorie du véhicule.
     *
     * @return "Utilitaire"
     */
    @Override
    public String getCategorie() {
        return "Utilitaire";
    }
}
