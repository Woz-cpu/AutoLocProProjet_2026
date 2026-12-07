package interfaces;

/**
 * Comportement d'un élément qui peut être assuré.
 */
public interface Assurable {
    /** Taux de base utilisé pour calculer la prime d'assurance. */
    double TAUX_BASE_ASSURANCE = 0.03;

    /**
     * Calcule la prime d'assurance journalière.
     *
     * @return la prime journalière
     */
    double calculerPrimeAssurance();

    /**
     * Indique si l'élément est assuré.
     *
     * @return true si une assurance a été souscrite
     */
    boolean estAssure();

    /**
     * Souscrit une assurance.
     *
     * @param montantFranchise le montant de la franchise
     */
    void souscrireAssurance(double montantFranchise);
}
