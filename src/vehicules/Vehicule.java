package vehicules;
import java.util.Objects;
public class Vehicule{
    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected boolean disponible;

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
        this.disponible =true;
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
        this.disponible =true;
    }
    //constructeur de copie
    public Vehicule(Vehicule v){
        System.out.println("Constructeur de copie appele");
        compteurVehicules++;
        if (v != null){
            this.immatriculation = v.immatriculation;
            this.marque = v.marque;
            this.modele = v.modele;
            this.kilometrage = v.kilometrage;
            this.tarifJournalier = v.tarifJournalier;
            this.disponible = v.disponible;
        }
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
    public boolean isDisponible() {
        return disponible;
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    //methode pour modifier le contenu de la copie
    public void rouler(int kilometrage){
        this.kilometrage += kilometrage;
    }
    // methode affichage
    public void afficherInfos(){
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='"+ marque + "', modele='" + modele +
        "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", disponible=" + disponible + "}");
    }
    @Override
    public String toString(){
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s"
        ,immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
    disponible ? "DISPONIBLE" : "INDISPONIBLE");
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
}