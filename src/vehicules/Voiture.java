package vehicules;

import interfaces.Maintenable;

/**
 * Classe représentant une voiture.
 */
public class Voiture extends Vehicule implements Maintenable {

    /** Nombre de places de la voiture. */
    private int nombrePlaces;
    /** Type de carburant (Essence, Diesel, Electrique...). */
    private String typeCarburant;
    /** Indique si la voiture a une boîte automatique. */
    private boolean boiteAutomatique;
    /** Kilométrage du prochain entretien. */
    private int kmProchainEntretien;

    /**
     * Constructeur d'initialisation.
     *
     * @param immat l'immatriculation
     * @param marque la marque
     * @param modele le modèle
     * @param tarif le tarif journalier
     * @param places le nombre de places
     * @param carburant le type de carburant
     * @param auto true si la boîte est automatique
     */
    public Voiture(String immat, String marque, String
    modele, double tarif, int places, String carburant,
    boolean auto) {

        super(immat, marque, modele, tarif);
        System.out.println("Constructeur d'initialisation Voiture appele");
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur par défaut.
     */
    public Voiture() {
        super();
        System.out.println("Constructeur par defaut Voiture appele");
        this.nombrePlaces = 0;
        this.typeCarburant = "N/A";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    /**
     * Constructeur de copie.
     *
     * @param v la voiture à copier
     */
    public Voiture(Voiture v) {
        super(v);
        System.out.println("Constructeur de copie Voiture appele");
        if (v != null) {
            this.nombrePlaces = v.nombrePlaces;
            this.typeCarburant = v.typeCarburant;
            this.boiteAutomatique = v.boiteAutomatique;
            this.kmProchainEntretien = v.kmProchainEntretien;
        }
        else {

            this.nombrePlaces = 0;
            this.typeCarburant = "N/A";
            this.boiteAutomatique = false;
            this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
        }

    }

    /**
     * Retourne le nombre de places.
     *
     * @return le nombre de places
     */
    public int getNombrePlaces() {
        return nombrePlaces;
    }

    /**
     * Modifie le nombre de places.
     *
     * @param nombrePlaces le nouveau nombre de places
     */
    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    /**
     * Retourne le type de carburant.
     *
     * @return le type de carburant
     */
    public String getTypeCarburant() {
        return typeCarburant;
    }

    /**
     * Modifie le type de carburant.
     *
     * @param typeCarburant le nouveau type de carburant
     */
    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }

    /**
     * Indique si la boîte de vitesses est automatique.
     *
     * @return true si la boîte est automatique
     */
    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    /**
     * Modifie le type de boîte de vitesses.
     *
     * @param boiteAutomatique true pour une boîte automatique
     */
    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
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
     * Indique si la voiture a besoin d'un entretien.
     *
     * @return true si le kilométrage a atteint le seuil d'entretien
     */
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    /**
     * Effectue l'entretien, planifie le suivant et remet la voiture disponible.
     */
    @Override
    public void effectuerEntretien() {
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien effectue");
        this.kmProchainEntretien = this.kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    /**
     * Complète l'affichage de Vehicule avec les infos de la voiture.
     *
     * @return le texte décrivant la voiture
     */
    @Override
    public String toString() {
        return super.toString() + String.format(" - %d places - %s - %s", //super -> afficher partie commune qui vient de Vehicule
            nombrePlaces, typeCarburant,
            boiteAutomatique ? "automatique" : "manuelle");
    }

    /**
     * Calcule le prix de la location : tarif x nbJours, -10% à partir de 7 jours.
     *
     * @param nbJours le nombre de jours de location
     * @return le prix de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total = total * 0.9;
        }
        return total;
    }

    /**
     * Retourne la catégorie du véhicule.
     *
     * @return "Voiture"
     */
    @Override
    public String getCategorie() {
        return "Voiture";
    }

}
