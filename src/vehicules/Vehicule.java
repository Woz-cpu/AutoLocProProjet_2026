package vehicules;
import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;
import java.util.Objects;

/**
 * Classe mère abstraite de tous les véhicules de l'agence.
 * Elle regroupe les attributs communs et implémente les comportements
 * d'assurance et de réservation.
 */
public abstract class Vehicule implements Assurable, Reservable {
    /** Immatriculation du véhicule, sert à l'identifier. */
    protected String immatriculation;
    /** Marque du véhicule. */
    protected String marque;
    /** Modèle du véhicule. */
    protected String modele;
    /** Kilométrage actuel du véhicule. */
    protected int kilometrage;
    /** Prix de location pour une journée. */
    protected double tarifJournalier;
    /** État du véhicule : disponible, loué ou en maintenance. */
    protected EtatVehicule etat;
    /** Indique si une assurance a été souscrite. */
    private boolean assure;
    /** Montant de la franchise d'assurance. */
    private double franchise;

    /** Nombre total de véhicules créés. */
    private static int compteurVehicules = 0;
    /** Devise utilisée pour tous les prix. */
    public static final String DEVISE = "EUR";

    /**
     * Constructeur par défaut : met des valeurs neutres ("N/A", 0) et l'état DISPONIBLE.
     */
    public Vehicule(){
        System.out.println("Constructeur par defaut appele");
        compteurVehicules++;
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier =0.0;
        this.etat =EtatVehicule.DISPONIBLE;
    }

    /**
     * Constructeur d'initialisation.
     *
     * @param immatriculation l'immatriculation du véhicule
     * @param marque la marque du véhicule
     * @param modele le modèle du véhicule
     * @param tarifJournalier le prix de location pour une journée
     */
    public Vehicule(String immatriculation, String marque,String modele, double tarifJournalier){
        System.out.println("Constructeur d'initialisation appele");
        compteurVehicules++;
        this.immatriculation =immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = 0;
        this.tarifJournalier = tarifJournalier;
        this.etat =EtatVehicule.DISPONIBLE;
    }

    /**
     * Constructeur de copie, utilisé uniquement par les sous-classes.
     *
     * @param v le véhicule à copier
     */
    protected Vehicule(Vehicule v){
        System.out.println("Constructeur de copie appele");
        compteurVehicules++;
        if (v != null){
            this.immatriculation = v.immatriculation;
            this.marque = v.marque;
            this.modele = v.modele;
            this.kilometrage = v.kilometrage;
            this.tarifJournalier = v.tarifJournalier;
            this.etat = v.etat;
        }
    }

    /**
     * Calcule le prix de la location, chaque catégorie a sa propre règle.
     *
     * @param nbJours le nombre de jours de location
     * @return le prix de la location en euros
     */
    public abstract double calculerTarifLocation(int nbJours);

    /**
     * Retourne le nom de la catégorie du véhicule (Voiture, Moto...).
     *
     * @return le nom de la catégorie
     */
    public abstract String getCategorie();

    /**
     * Affiche un message de log pour le véhicule.
     *
     * @param action l'action à afficher dans le log
     */
    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }

    /**
     * Retourne le nombre total de véhicules créés.
     *
     * @return le compteur de véhicules
     */
    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    /**
     * Retourne l'immatriculation du véhicule.
     *
     * @return l'immatriculation
     */
    public String getImmatriculation() {
        return immatriculation;
    }

    /**
     * Retourne la marque du véhicule.
     *
     * @return la marque
     */
    public String getMarque() {
        return marque;
    }

    /**
     * Modifie la marque du véhicule.
     *
     * @param marque la nouvelle marque
     */
    public void setMarque(String marque) {
        this.marque = marque;
    }

    /**
     * Retourne le modèle du véhicule.
     *
     * @return le modèle
     */
    public String getModele() {
        return modele;
    }

    /**
     * Modifie le modèle du véhicule.
     *
     * @param modele le nouveau modèle
     */
    public void setModele(String modele) {
        this.modele = modele;
    }

    /**
     * Retourne le kilométrage du véhicule.
     *
     * @return le kilométrage
     */
    public int getKilometrage() {
        return kilometrage;
    }

    /**
     * Modifie le kilométrage. Une valeur négative est refusée avec un message d'erreur.
     *
     * @param kilometrage le nouveau kilométrage
     */
    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0){
            System.out.println("Erreur : le kilometrage ne peut pas etre negatif");
        } else {
            this.kilometrage = kilometrage;
        }
    }

    /**
     * Retourne le tarif journalier.
     *
     * @return le tarif journalier
     */
    public double getTarifJournalier() {
        return tarifJournalier;
    }

    /**
     * Modifie le tarif journalier. Une valeur négative est refusée avec un message d'erreur.
     *
     * @param tarifJournalier le nouveau tarif journalier
     */
    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0){
            System.out.println("Erreur : le tarif ne peut pas etre negatif");
        } else {
            this.tarifJournalier = tarifJournalier;
        }
    }

    /**
     * Indique si le véhicule est disponible.
     *
     * @return true si l'état est DISPONIBLE
     */
    public boolean isDisponible() {
        return etat ==EtatVehicule.DISPONIBLE;
    }

    /**
     * Retourne l'état du véhicule (disponible, loué ou en maintenance).
     *
     * @return l'état du véhicule
     */
    public EtatVehicule getEtat() {
        return etat;
    }

    /**
     * Modifie l'état du véhicule.
     *
     * @param etat le nouvel état
     */
    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    /**
     * Ajoute des kilomètres au kilométrage du véhicule.
     *
     * @param kilometrage le nombre de kilomètres parcourus
     */
    public void rouler(int kilometrage){
        this.kilometrage += kilometrage;
    }

    /**
     * Affiche toutes les informations du véhicule dans la console.
     */
        public void afficherInfos(){
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='"+ marque + "', modele='" + modele +
        "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", etat=" + etat + "}");
    }

    /**
     * Retourne une description du véhicule.
     *
     * @return le texte décrivant le véhicule
     */
        @Override
    public String toString(){
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }

    /**
     * Deux véhicules sont égaux s'ils ont la même immatriculation.
     *
     * @param obj l'objet à comparer
     * @return true si les deux véhicules ont la même immatriculation
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return Objects.equals(this.immatriculation, autre.immatriculation);
    }

    /**
     * Calcule le hashCode à partir de l'immatriculation, comme equals().
     *
     * @return le hashCode du véhicule
     */
    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }

    /**
     * Indique si le véhicule peut être réservé.
     *
     * @return true si le véhicule est disponible
     */
    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /**
     * Réserve le véhicule pour un client : l'état passe à LOUE.
     *
     * @param client le client qui loue le véhicule
     * @param dureeJours la durée de la location en jours
     */
    @Override
    public void reserver(Client client, int dureeJours) {
        etat = EtatVehicule.LOUE;
    }

    /**
     * Libère le véhicule : l'état repasse à DISPONIBLE.
     */
    @Override
    public void libererReservation() {
        etat = EtatVehicule.DISPONIBLE;
    }

    /**
     * Calcule la prime d'assurance journalière du véhicule.
     *
     * @return la prime journalière (taux de base x tarif journalier)
     */
    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    /**
     * Indique si le véhicule est assuré.
     *
     * @return true si une assurance a été souscrite
     */
    @Override
    public boolean estAssure() {
        return assure;
    }

    /**
     * Souscrit une assurance pour le véhicule.
     *
     * @param montantFranchise le montant de la franchise
     */
    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.franchise = montantFranchise;
        this.assure = true;
    }
}
