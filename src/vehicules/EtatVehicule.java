package vehicules;

/**
 * États possibles d'un véhicule dans l'agence.
 */
public enum EtatVehicule {
    /** Le véhicule peut être loué. */
    DISPONIBLE,
    /** Le véhicule est en cours de location. */
    LOUE,
    /** Le véhicule est en cours d'entretien. */
    EN_MAINTENANCE
}
