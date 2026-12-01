package vehicules;

public class Moto extends Vehicule {
    
    private int cylindree;
    private boolean sidecar;

    public Moto(String immat, String marque, String modele, double tarif, int cylindree, boolean sidecar) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        this.sidecar = sidecar;
    }

    public Moto(Moto m) {
        super(m);
        if (m != null) {
            this.cylindree = m.cylindree;
            this.sidecar = m.sidecar;
        } else {
            this.cylindree = 0;
            this.sidecar = false;
        }
    }

    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    public boolean hasSidecar() {
        return sidecar;
    }

    public void setSidecar(boolean sidecar) {
        this.sidecar = sidecar;
    }
    
}
