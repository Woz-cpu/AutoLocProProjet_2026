package clients;

public class Client { // Classe représentant un client
    private String nom;
    private String prenom;
    private final String numeroPermis;
    private String telephone;
    private int anneeNaissance;

    public Client() { // Constructeur par défaut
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

    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) { // Constructeur d'initialisation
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

    public Client(Client c) { // Constructeur de copie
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

    public int calculerAge(int anneeCourante) { // Méthode pour calculer l'âge du client
        return anneeCourante - anneeNaissance;
    }

    public String getNom() { // Getter pour le nom
        return nom;
    }
    public String getPrenom() { //Getter pour le prenom
        return prenom;
    }
    public String getNumeroPermis() { // Getter pour le numero de permis
        return numeroPermis;
    }
    public String getTelephone() { // Getter pour le numero de telephone
        return telephone;
    }
    public int getAnneeNaissance() { // Getter pour l'annee de naissance
        return anneeNaissance;
    }

    public void setNom(String nom) { // Setter pour le nom
        this.nom = nom;
    }
    public void setPrenom(String prenom) { // Setter pour le prenom
        this.prenom = prenom;
    }
    public void setTelephone(String telephone) { // Setter pour le numero de telephone
        this.telephone = telephone;
    }
    public void setAnneeNaissance(int anneeNaissance) { // Setter pour l'annee de naissance
        this.anneeNaissance = anneeNaissance;
    }

    private static int compteurClients = 0;

    public static int getCompteurClients() { // Getter pour le compteur de clients
        return compteurClients;
    }

    @Override
    public boolean equals(Object obj) { // Deux clients sont égaux s'ils ont le même numéro de permis
        if (!(obj instanceof Client)) return false; // null ou pas un Client
        Client autre = (Client) obj;
        return numeroPermis.equals(autre.numeroPermis);
    }

    @Override
    public String toString() {
        return nom + " " + prenom + " - permis " + numeroPermis + " - tel " + telephone + " - ne en " + anneeNaissance;
    }

    @Override
    public int hashCode() { // Même attribut que equals()
        return numeroPermis.hashCode();
    }
    public double calculerRemise() {
        return 0.0;
    }
}
