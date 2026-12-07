package clients;

public class Entreprise extends Client {

    private String raisonSociale;
    private String siret;

    public Entreprise(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, String raisonSociale, String siret) { // Constructeur d'initialisation
        
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur d'initialisation Entreprise appele");
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    public Entreprise() { // Constructeur par défaut
        super();
        System.out.println("Constructeur par defaut Entreprise appele");
        this.raisonSociale = "N/A";
        this.siret = "N/A";
    }

    public Entreprise(Entreprise e) { // Constructeur de copie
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

    @Override
    public double calculerRemise() { // Remise de 10% pour les entreprises
        return 0.10;
    }
    public void setRaisonSociale(String raisonSociale) { // Setter pour la raison sociale
        this.raisonSociale = raisonSociale;
    }
    public String getRaisonSociale() { // Getter pour la raison sociale
        return raisonSociale;
    }
    public void setSiret(String siret) { // Setter pour le SIRET
        this.siret = siret;
    }
    public String getSiret() { // Getter pour le SIRET
        return siret;
    }

    @Override
    public String toString() { // Complète l'affichage de Client
        return super.toString() + " - " + raisonSociale + " - siret " + siret;
    }
}
