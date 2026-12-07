package vehicules;

import interfaces.Maintenable;

/**
 * Classe représentant une moto.
 */
public class Moto extends Vehicule implements Maintenable {

    /** Cylindrée de la moto en cm3. */
    private int cylindree;
    /** Kilométrage du prochain entretien. */
    private int kmProchainEntretien;

    /**
     * Constructeur d'initialisation.
     *
     * @param immat l'immatriculation
     * @param marque la marque
     * @param modele le modèle
     * @param tarif le tarif journalier
     * @param cylindree la cylindrée en cm3
     */
    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur d'initialisation Moto appele");
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur par défaut.
     */
    public Moto() {
        super();
        System.out.println("Constructeur par defaut Moto appele");
        this.cylindree = 0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur de copie.
     *
     * @param m la moto à copier
     */
    public Moto(Moto m) {
        super(m);
        System.out.println("Constructeur de copie Moto appele");
        if (m != null) {
            this.cylindree = m.cylindree;
            this.kmProchainEntretien = m.kmProchainEntretien;
        } else {
            this.cylindree = 0;
            this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        }
    }

    /**
     * Retourne la cylindrée.
     *
     * @return la cylindrée en cm3
     */
    public int getCylindree() {
        return cylindree;
    }

    /**
     * Modifie la cylindrée.
     *
     * @param cylindree la nouvelle cylindrée en cm3
     */
    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    /**
     * Indique si le permis A2 ou A est requis pour conduire la moto.
     *
     * @return true si la cylindrée est supérieure à 125 cm3
     */
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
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
     * Indique si la moto a besoin d'un entretien.
     *
     * @return true si le kilométrage a atteint le seuil d'entretien
     */
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    /**
     * Effectue l'entretien, planifie le suivant et remet la moto disponible.
     */
    @Override
    public void effectuerEntretien() {
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien effectue");
        this.kmProchainEntretien = this.kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    /**
     * Complète l'affichage de Vehicule avec la cylindrée.
     *
     * @return le texte décrivant la moto
     */
    @Override
    public String toString() {
        return super.toString() + " - " + cylindree + " cm3";
    }

    /**
     * Calcule le prix de la location : tarif x nbJours, sans remise.
     *
     * @param nbJours le nombre de jours de location
     * @return le prix de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
    }

    /**
     * Retourne la catégorie du véhicule.
     *
     * @return "Moto"
     */
    @Override
    public String getCategorie() {
        return "Moto";
    }
}
