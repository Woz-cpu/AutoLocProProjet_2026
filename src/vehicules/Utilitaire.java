package vehicules;

public class Utilitaire extends Vehicule { // Classe représentant un véhicule utilitaire
    private final double volumeChargement; //en m3
    private final double capaciteCharge; //en kg

    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capaciteCharge) { // Constructeur d'initialisation
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur d'initialisation Utilitaire appele");
        this.volumeChargement = volume;
        this.capaciteCharge = capaciteCharge;
    }

    public Utilitaire() { // Constructeur par défaut
        super();
        System.out.println("Constructeur par defaut Utilitaire appele");
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
    }

    public Utilitaire(Utilitaire u) { // Constructeur de copie
        super(u);
        System.out.println("Constructeur de copie Utilitaire appele");
        if (u != null) {
            this.volumeChargement = u.volumeChargement;
            this.capaciteCharge = u.capaciteCharge;
        } else {
            this.volumeChargement = 0.0;
            this.capaciteCharge = 0.0;
        }
    }
    public boolean peutTransporter(double poidsKg) { // Méthode pour vérifier si le véhicule peut transporter un certain poids
        if (poidsKg <= capaciteCharge) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() { // Complète l'affichage de Vehicule avec le volume et la capacité
        return super.toString() + " - " + volumeChargement + " m3 - " + capaciteCharge + " kg";
    }

    @Override
    public double calculerTarifLocation(int nbJours) { // tarif x nbJours + 20 EUR de frais fixes
        return tarifJournalier * nbJours + 20;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
    }
}
