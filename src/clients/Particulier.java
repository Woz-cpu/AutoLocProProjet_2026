package clients;

/**
 * Classe représentant un client particulier.
 */
public class Particulier extends Client {
    /** Indique si le client est assuré depuis plus d'un an. */
    private boolean estAssurePlusUnAn;

    /**
     * Constructeur d'initialisation.
     *
     * @param nom le nom
     * @param prenom le prénom
     * @param numeroPermis le numéro de permis
     * @param telephone le numéro de téléphone
     * @param anneeNaissance l'année de naissance
     * @param estAssurePlusUnAn true si le client est assuré depuis plus d'un an
     */
    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur d'initialisation Particulier appele");
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /**
     * Constructeur par défaut.
     */
    public Particulier() {
        super();
        System.out.println("Constructeur par defaut Particulier appele");
        this.estAssurePlusUnAn = false;
    }

    /**
     * Constructeur de copie.
     *
     * @param p le particulier à copier
     */
    public Particulier(Particulier p) {
        super(p);
        System.out.println("Constructeur de copie Particulier appele");
        if (p != null) {
            this.estAssurePlusUnAn = p.estAssurePlusUnAn;
        } else {
            this.estAssurePlusUnAn = false;
        }
    }

    /**
     * Retourne la remise du particulier.
     *
     * @return 0.05 si le client est assuré depuis plus d'un an, sinon 0.0
     */
    @Override
    public double calculerRemise() {
        return estAssurePlusUnAn ? 0.05 : 0.0;
    }

    /**
     * Indique si le particulier est assuré depuis plus d'un an.
     *
     * @return true si le client est assuré depuis plus d'un an
     */
    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    /**
     * Modifie l'ancienneté de l'assurance.
     *
     * @param estAssurePlusUnAn true si le client est assuré depuis plus d'un an
     */
    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /**
     * Complète l'affichage de Client avec l'ancienneté de l'assurance.
     *
     * @return le texte décrivant le particulier
     */
    @Override
    public String toString() {
        return super.toString() + " - assure depuis plus d'un an : " + (estAssurePlusUnAn ? "oui" : "non");
    }
}
