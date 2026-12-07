package vehicules;

import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable { // Classe représentant une voiture

    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien;


    public Voiture(String immat, String marque, String
    modele, double tarif, int places, String carburant,
    boolean auto) { // Constructeur d'initialisation

        super(immat, marque, modele, tarif);
        System.out.println("Constructeur d'initialisation Voiture appele");
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture() { // Constructeur par défaut
        super();
        System.out.println("Constructeur par defaut Voiture appele");
        this.nombrePlaces = 0;
        this.typeCarburant = "N/A";
        this.boiteAutomatique = false;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Voiture(Voiture v) { // Constructeur de copie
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
    public int getNombrePlaces() { // Méthode pour obtenir le nombre de places
        return nombrePlaces;
    }
    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }
    public String getTypeCarburant() {
        return typeCarburant;
    }
    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }
    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }
    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) { // Fixe le kilométrage du prochain entretien
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() { // Retourne true si le kilométrage a atteint le seuil d'entretien
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() { // Effectue l'entretien et remet le véhicule disponible
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("Entretien effectue");
        this.kmProchainEntretien = this.kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    // toString pour completer l'affichage vehicule avec les infos de la voiture
    @Override
    public String toString() {
        return super.toString() + String.format(" - %d places - %s - %s", //super -> afficher partie commune qui vient de Vehicule
            nombrePlaces, typeCarburant,
            boiteAutomatique ? "automatique" : "manuelle");
    }

    @Override
    public double calculerTarifLocation(int nbJours) { // tarif x nbJours, -10% a partir de 7 jours
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total = total * 0.9;
        }
        return total;
    }

    @Override
    public String getCategorie() {
        return "Voiture";
    }

}