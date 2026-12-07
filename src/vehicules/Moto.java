package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable { // Classe représentant une moto

    private int cylindree; // en cm3
    private int kmProchainEntretien;

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) { // Constructeur d'initialisation
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur d'initialisation Moto appele");
        this.cylindree = cylindree;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Moto() { // Constructeur par défaut
        super();
        System.out.println("Constructeur par defaut Moto appele");
        this.cylindree = 0;
        this.kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    }

    public Moto(Moto m) { // Constructeur de copie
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

    public int getCylindree() { // Getter pour la cylindrée
        return cylindree;
    }

    public void setCylindree(int cylindree) { // Setter pour la cylindrée
        this.cylindree = cylindree;
    }

    public boolean necessitePermisA2OuA() { // Méthode pour savoir si le permis A2 ou A est requis (cylindree > 125)
        return cylindree > 125;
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

    @Override
    public String toString() { // Complète l'affichage de Vehicule avec la cylindrée
        return super.toString() + " - " + cylindree + " cm3";
    }

    @Override
    public double calculerTarifLocation(int nbJours) { // tarif x nbJours, pas de remise
        return tarifJournalier * nbJours;
    }

    @Override
    public String getCategorie() {
        return "Moto";
    }
}