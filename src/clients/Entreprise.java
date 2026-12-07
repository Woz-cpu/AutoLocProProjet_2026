package clients;

/**
 * Classe représentant un client professionnel (entreprise).
 */
public class Entreprise extends Client {

    /** Raison sociale de l'entreprise. */
    private String raisonSociale;
    /** Numéro SIRET de l'entreprise. */
    private String siret;

    /**
     * Constructeur d'initialisation.
     *
     * @param nom le nom du contact
     * @param prenom le prénom du contact
     * @param numeroPermis le numéro de permis
     * @param telephone le numéro de téléphone
     * @param anneeNaissance l'année de naissance
     * @param raisonSociale le nom de l'entreprise
     * @param siret le numéro SIRET
     */
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret) {

        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur d'initialisation Entreprise appele");
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    /**
     * Constructeur par défaut.
     */
    public Entreprise() {
        super();
        System.out.println("Constructeur par defaut Entreprise appele");
        this.raisonSociale = "N/A";
        this.siret = "N/A";
    }

    /**
     * Constructeur de copie.
     *
     * @param e l'entreprise à copier
     */
    public Entreprise(Entreprise e) {
        super(e);
        System.out.println("Constructeur de copie Entreprise appele");
        if (e != null) {
            this.raisonSociale = e.raisonSociale;
            this.siret = e.siret;
        } else {
            this.raisonSociale = "N/A";
            this.siret = "N/A";
        }
    }

    /**
     * Retourne la remise des entreprises.
     *
     * @return 0.10 (10% de remise)
     */
    @Override
    public double calculerRemise() {
        return 0.10;
    }

    /**
     * Modifie la raison sociale.
     *
     * @param raisonSociale la nouvelle raison sociale
     */
    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    /**
     * Retourne la raison sociale.
     *
     * @return la raison sociale
     */
    public String getRaisonSociale() {
        return raisonSociale;
    }

    /**
     * Modifie le numéro SIRET.
     *
     * @param siret le nouveau numéro SIRET
     */
    public void setSiret(String siret) {
        this.siret = siret;
    }

    /**
     * Retourne le numéro SIRET.
     *
     * @return le numéro SIRET
     */
    public String getSiret() {
        return siret;
    }

    /**
     * Complète l'affichage de Client avec la raison sociale et le SIRET.
     *
     * @return le texte décrivant l'entreprise
     */
    @Override
    public String toString() {
        return super.toString() + " - " + raisonSociale + " - siret " + siret;
    }
}
