package vehicules;
import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;
import java.util.Objects;

public abstract class Vehicule implements Assurable, Reservable {
    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;
    private boolean assure;
    private double franchise;

    private static int compteurVehicules = 0;
    public static final String DEVISE = "EUR";

//constructeur neutre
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
    //initialisation neutre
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
    //constructeur de copie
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

    //calcule le prix de la location, chaque categorie a sa propre regle
    public abstract double calculerTarifLocation(int nbJours);

    //retourne le nom de la categorie (Voiture, Moto...)
    public abstract String getCategorie();

    //affiche un message de log pour le vehicule
    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }
//compteur vehicule
    public static int getCompteurVehicules() {
        return compteurVehicules;
    }
    
    public String getImmatriculation() {
        return immatriculation;
    }
    public String getMarque() {
        return marque;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }
    public String getModele() {
        return modele;
    }
    public void setModele(String modele) {
        this.modele = modele;
    }
    public int getKilometrage() {
        return kilometrage;
    }
    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0){
            System.out.println("Erreur : le kilometrage ne peut pas etre negatif");
        } else {
            this.kilometrage = kilometrage;
        }
    }
    public double getTarifJournalier() {
        return tarifJournalier;
    }
    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0){
            System.out.println("Erreur : le tarif ne peut pas etre negatif");
        } else {
            this.tarifJournalier = tarifJournalier;
        }
    }

    //retourner true si l'état du vehicule est dispo
    public boolean isDisponible() {
        return etat ==EtatVehicule.DISPONIBLE;
    }
    //retourner l'état du véhicule sous forme de texte (dispo, loué ou en maintenance)
    public EtatVehicule getEtat() {
        return etat;
    }//modifie l'état vehicule (met a jour le nouvel état du véhicule)
    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    //methode pour modifier le contenu de la copie
    public void rouler(int kilometrage){
        this.kilometrage += kilometrage;
    }
    // methode affichage
        public void afficherInfos(){
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='"+ marque + "', modele='" + modele +
        "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", etat=" + etat + "}");
    }
        @Override
    public String toString(){
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return Objects.equals(this.immatriculation, autre.immatriculation);
    }
    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }
    //indique si le véhicule peut être réservé et renvoie true si le vehicule est dispo
    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }
    // Réserve le véhicule pour un client et l'état devient loué et la durée est attribuée
    @Override
    public void reserver(Client client, int dureeJours) {
        etat = EtatVehicule.LOUE;
    }
    //Libère le véhicule (redevient disponible)
    @Override
    public void libererReservation() {
        etat = EtatVehicule.DISPONIBLE;
    }

    //Calcule la prime d'assurance journaliere du vehicule
    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    //indique si le véhicule est assuré
    @Override
    public boolean estAssure() {
        return assure;
    }

    //Souscrit une assurance pour le véhicule
    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.franchise = montantFranchise;
        this.assure = true;
    }
}