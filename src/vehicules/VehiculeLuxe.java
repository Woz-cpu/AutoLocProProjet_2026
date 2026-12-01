package vehicules;

public class VehiculeLuxe extends Voiture {

    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) { // Constructeur d'initialisation
        super(immat, marque, modele, tarif, places, carburant, auto);
    }

    public VehiculeLuxe() { // Constructeur par défaut
        super();
        
    }
    public VehiculeLuxe(VehiculeLuxe v) { // Constructeur de copie
        super(v);
    }
}
