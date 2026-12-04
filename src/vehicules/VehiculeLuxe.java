package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options; 

    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto, boolean chauffeur, String[] options) { // Constructeur d'initialisation
        super(immat, marque, modele, tarif, places, carburant, auto);
        this.chauffeurInclus = chauffeur;
        this.options = options;
    }

    public VehiculeLuxe() { // Constructeur par défaut
        super();
        this.chauffeurInclus = false;
        this.options = new String[0];
    }
    public VehiculeLuxe(VehiculeLuxe v, boolean chauffeur, String[] options) { // Constructeur de copie
        super(v);
        this.chauffeurInclus = chauffeur;
        this.options = options;
    }
}
