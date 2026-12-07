package clients;

/**
 * Classe représentant un client de l'agence.
 */
public class Client {
    /** Nom du client. */
    private String nom;
    /** Prénom du client. */
    private String prenom;
    /** Numéro de permis, unique et non modifiable. */
    private final String numeroPermis;
    /** Numéro de téléphone du client. */
    private String telephone;
    /** Année de naissance du client. */
    private int anneeNaissance;

    /**
     * Constructeur par défaut : chaînes à "N/A" et année de naissance à 2000.
     */
    public Client() {
    this.nom = "N/A";
    this.prenom = "N/A";
    this.numeroPermis = "N/A";
    this.telephone = "N/A";
    this.anneeNaissance = 2000;
    compteurClients++;
    System.out.println("Client cree via le constructeur par defaut :");
    System.out.println("Nom: " + this.nom);
    System.out.println("Prenom: " + this.prenom);
    System.out.println("Numero de permis: " + this.numeroPermis);
    System.out.println("Telephone: " + this.telephone);
    System.out.println("Annee de naissance: " + this.anneeNaissance);
    System.out.println("Nombre de clients crees: " + compteurClients);
    }

    /**
     * Constructeur d'initialisation.
     *
     * @param nom le nom
     * @param prenom le prénom
     * @param numeroPermis le numéro de permis, sert à identifier le client
     * @param telephone le numéro de téléphone
     * @param anneeNaissance l'année de naissance
     */
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
        System.out.println("Client cree via le constructeur d'initialisation :");
        System.out.println("Nom: " + this.nom);
        System.out.println("Prenom: " + this.prenom);
        System.out.println("Numero de permis: " + this.numeroPermis);
        System.out.println("Telephone: " + this.telephone);
        System.out.println("Annee de naissance: " + this.anneeNaissance);
        System.out.println("Nombre de clients crees: " + compteurClients);
    }

    /**
     * Constructeur de copie.
     *
     * @param c le client à copier
     */
    public Client(Client c) {
    if (c != null) {
        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;}
    else {
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
    }
    compteurClients++;
    System.out.println("Client cree via le constructeur de copie :");}

    /**
     * Calcule l'âge du client.
     *
     * @param anneeCourante l'année actuelle
     * @return l'âge du client
     */
    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    /**
     * Retourne le nom.
     *
     * @return le nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le prénom.
     *
     * @return le prénom
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Retourne le numéro de permis.
     *
     * @return le numéro de permis
     */
    public String getNumeroPermis() {
        return numeroPermis;
    }

    /**
     * Retourne le numéro de téléphone.
     *
     * @return le numéro de téléphone
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Retourne l'année de naissance.
     *
     * @return l'année de naissance
     */
    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    /**
     * Modifie le nom.
     *
     * @param nom le nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Modifie le prénom.
     *
     * @param prenom le nouveau prénom
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Modifie le numéro de téléphone.
     *
     * @param telephone le nouveau numéro de téléphone
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Modifie l'année de naissance.
     *
     * @param anneeNaissance la nouvelle année de naissance
     */
    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }

    /** Nombre total de clients créés. */
    private static int compteurClients = 0;

    /**
     * Retourne le nombre total de clients créés.
     *
     * @return le compteur de clients
     */
    public static int getCompteurClients() {
        return compteurClients;
    }

    /**
     * Deux clients sont égaux s'ils ont le même numéro de permis.
     *
     * @param obj l'objet à comparer
     * @return true si les deux clients ont le même numéro de permis
     */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Client)) return false; // null ou pas un Client
        Client autre = (Client) obj;
        return numeroPermis.equals(autre.numeroPermis);
    }

    /**
     * Retourne une description du client.
     *
     * @return le texte décrivant le client
     */
    @Override
    public String toString() {
        return nom + " " + prenom + " - permis " + numeroPermis + " - tel " + telephone + " - ne en " + anneeNaissance;
    }

    /**
     * Calcule le hashCode à partir du numéro de permis, comme equals().
     *
     * @return le hashCode du client
     */
    @Override
    public int hashCode() {
        return numeroPermis.hashCode();
    }

    /**
     * Retourne la remise accordée au client. Pas de remise par défaut.
     *
     * @return la remise (0.0 = aucune remise)
     */
    public double calculerRemise() {
        return 0.0;
    }
}
