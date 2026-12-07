package interfaces;

/**
 * Comportement d'un véhicule qui nécessite un entretien selon le kilométrage.
 */
public interface Maintenable {
    /** Nombre de kilomètres entre deux entretiens. */
    int KM_ENTRE_ENTRETIENS = 10000;

    /**
     * Fixe le kilométrage du prochain entretien.
     *
     * @param kmProchainEntretien le kilométrage du prochain entretien
     */
    void planifierEntretien(int kmProchainEntretien);

    /**
     * Indique si un entretien est nécessaire.
     *
     * @return true si le kilométrage du prochain entretien est atteint
     */
    boolean necessiteEntretien();

    /**
     * Effectue l'entretien et planifie le suivant.
     */
    void effectuerEntretien();
}
