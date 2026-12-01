package vehicules;
public class Utilitaire extends Vehicule { // Classe représentant un véhicule utilitaire
    private final double volumeChargement; //en m3
    private final double capacite; //en kg

    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) { // Constructeur d'initialisation
        super(immat, marque, modele, tarif);
        this.volumeChargement = volume;
        this.capacite = capacite;
    }

    public Utilitaire() { // Constructeur par défaut
        super();
        this.volumeChargement = 0.0;
        this.capacite = 0.0;
    }

    public Utilitaire(Utilitaire u) { // Constructeur de copie
        super(u);
        if (u != null) {
            this.volumeChargement = u.volumeChargement;
            this.capacite = u.capacite;
        } else {
            this.volumeChargement = 0.0;
            this.capacite = 0.0;
        }
    }
    public boolean peutTransporter(double poidsKg) { // Méthode pour vérifier si le véhicule peut transporter un certain poids
        if (poidsKg <= capacite) {
            return true;
        } else {
            return false;
        }
    }
}
