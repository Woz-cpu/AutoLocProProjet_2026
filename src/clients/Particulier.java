package clients;

public class Particulier extends Client {
    private boolean estAssurePlusUnAn;

    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    @Override
    public double calculerRemise() {
        return estAssurePlusUnAn ? 0.05 : 0.0;
    }

    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }
}
