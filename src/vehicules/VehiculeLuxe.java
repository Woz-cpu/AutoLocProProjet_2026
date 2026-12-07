package vehicules;

/**
 * Classe représentant une voiture de luxe, avec chauffeur possible et options premium.
 */
public class VehiculeLuxe extends Voiture {
    /** Indique si un chauffeur est inclus dans la location. */
    private boolean chauffeurInclus;
    /** Liste des options premium du véhicule. */
    private String[] options;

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
     * @param chauffeur true si un chauffeur est inclus
     * @param options la liste des options premium
     */
    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto, boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        System.out.println("Constructeur d'initialisation VehiculeLuxe appele");
        this.chauffeurInclus = chauffeur;
        this.options = (options != null) ? options.clone() : new String[0];
    }

    /**
     * Constructeur par défaut.
     */
    public VehiculeLuxe() {
        super();
        System.out.println("Constructeur par defaut VehiculeLuxe appele");
        this.chauffeurInclus = false;
        this.options = new String[0];
    }

    /**
     * Constructeur de copie.
     *
     * @param v le véhicule de luxe à copier
     */
    public VehiculeLuxe(VehiculeLuxe v) {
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

    /**
     * Indique si un chauffeur est inclus.
     *
     * @return true si un chauffeur est inclus
     */
    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    /**
     * Retourne une copie de la liste des options.
     *
     * @return les options premium
     */
    public String[] getOptions() {
        return options.clone();
    }

    /**
     * Complète l'affichage de Voiture avec le chauffeur et les options.
     *
     * @return le texte décrivant le véhicule de luxe
     */
    @Override
    public String toString() {
        return super.toString() + " - chauffeur : " + (chauffeurInclus ? "oui" : "non") + " - options : " + String.join(", ", options);
    }

    /**
     * Calcule le prix de la location : tarif Voiture x 1.5, + 80 EUR par jour si chauffeur inclus.
     *
     * @param nbJours le nombre de jours de location
     * @return le prix de la location en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            total = total + 80 * nbJours;
        }
        return total;
    }

    /**
     * Retourne la catégorie du véhicule.
     *
     * @return "Luxe"
     */
    @Override
    public String getCategorie() {
        return "Luxe";
    }
}
