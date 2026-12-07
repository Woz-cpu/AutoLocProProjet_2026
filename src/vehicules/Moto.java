package vehicules;

public class Moto extends Vehicule { // Classe représentant une moto

    private int cylindree; // en cm3

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) { // Constructeur d'initialisation
        super(immat, marque, modele, tarif);
        System.out.println("Constructeur d'initialisation Moto appele");
        this.cylindree = cylindree;
    }

    public Moto() { // Constructeur par défaut
        super();
        System.out.println("Constructeur par defaut Moto appele");
        this.cylindree = 0;
    }

    public Moto(Moto m) { // Constructeur de copie
        super(m);
        System.out.println("Constructeur de copie Moto appele");
        if (m != null) {
            this.cylindree = m.cylindree;
        } else {
            this.cylindree = 0;
        }
    }

    public int getCylindree() { // Getter pour la cylindrée
        return cylindree;
    }

    public void setCylindree(int cylindree) { // Setter pour la cylindrée
        this.cylindree = cylindree;
    }

    public boolean necessitePermisA2OuA() { // Méthode pour savoir si le permis A2 ou A est requis (cylindree > 125)
        return cylindree > 125;
    }

    @Override
    public String toString() { // Complète l'affichage de Vehicule avec la cylindrée
        return super.toString() + " - " + cylindree + " cm3";
    }

    @Override
    public double calculerTarifLocation(int nbJours) { // tarif x nbJours, pas de remise
        return tarifJournalier * nbJours;
    }

    @Override
    public String getCategorie() {
        return "Moto";
    }
}
