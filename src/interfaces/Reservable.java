package interfaces;

import clients.Client;

/**
 * Comportement d'un élément qui peut être réservé par un client.
 */
public interface Reservable {
    /**
     * Indique si l'élément peut être réservé.
     *
     * @return true s'il est disponible
     */
    boolean estDisponiblePourReservation();

    /**
     * Réserve l'élément pour un client.
     *
     * @param client le client qui réserve
     * @param dureeJours la durée de la réservation en jours
     */
    void reserver(Client client, int dureeJours);

    /**
     * Libère la réservation, l'élément redevient disponible.
     */
    void libererReservation();
}
