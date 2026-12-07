package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options; 

    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto, boolean chauffeur, String[] options) { // Constructeur d'initialisation
        super(immat, marque, modele, tarif, places, carburant, auto);
        System.out.println("Constructeur d'initialisation VehiculeLuxe appele");
        this.chauffeurInclus = chauffeur;
        this.options = (options != null) ? options.clone() : new String[0];
    }

    public VehiculeLuxe() { // Constructeur par défaut
        super();
        System.out.println("Constructeur par defaut VehiculeLuxe appele");
        this.chauffeurInclus = false;
        this.options = new String[0];
    }
    public VehiculeLuxe(VehiculeLuxe v) { // Constructeur de copie
    super(v);
    System.out.println("Constructeur de copie VehiculeLuxe appele");
    if (v != null) {
        this.chauffeurInclus = v.chauffeurInclus;
        this.options = v.options.clone();
    }
    else {
        this.chauffeurInclus = false;
        this.options = new String[0];
    }
    }

    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    public String[] getOptions() {
        return options.clone();
    }

    @Override
    public String toString() { // Complète l'affichage de Voiture avec le chauffeur et les options
        return super.toString() + " - chauffeur : " + (chauffeurInclus ? "oui" : "non") + " - options : " + String.join(", ", options);
    }

    @Override
    public double calculerTarifLocation(int nbJours) { // tarif Voiture x 1.5, + 80 EUR par jour si chauffeur
        double total = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            total = total + 80 * nbJours;
        }
        return total;
    }

    @Override
    public String getCategorie() {
        return "Luxe";
    }
}
