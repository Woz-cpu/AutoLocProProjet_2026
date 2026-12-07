package clients;

public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn) { // Constructeur d'initialisation
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        System.out.println("Constructeur d'initialisation Particulier appele");
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    public Particulier() { // Constructeur par défaut
        super();
        System.out.println("Constructeur par defaut Particulier appele");
        this.estAssurePlusUnAn = false;
    }

    public Particulier(Particulier p) { // Constructeur de copie
        super(p);
        System.out.println("Constructeur de copie Particulier appele");
        if (p != null) {
            this.estAssurePlusUnAn = p.estAssurePlusUnAn;
        } else {
            this.estAssurePlusUnAn = false;
        }
    }

    @Override
    public double calculerRemise() { // Remise de 5% si le particulier est assuré depuis plus d'un an
        return estAssurePlusUnAn ? 0.05 : 0.0;
    }

    public boolean isEstAssurePlusUnAn() { // Getter pour savoir si le particulier est assuré depuis plus d'un an
        return estAssurePlusUnAn;
    }

    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) { // Setter pour savoir si le particulier est assuré depuis plus d'un an
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    @Override
    public String toString() { // Complète l'affichage de Client
        return super.toString() + " - assure depuis plus d'un an : " + (estAssurePlusUnAn ? "oui" : "non");
    }
}
