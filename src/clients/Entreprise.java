package clients;

public class Entreprise extends Client {

    private String raisonSociale;
    private String siret;

    public Entreprise(String nom, String prenom, String numeroPermis, String telephone,
                      int anneeNaissance, String raisonSociale, String siret) {
        
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    @Override
    public double calculerRemise() {
        return 0.10;
    }
    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }
    public String getRaisonSociale() {
        return raisonSociale;
    }
    public void setSiret(String siret) {
        this.siret = siret;
    }
    public String getSiret() {
        return siret;
    }
}
