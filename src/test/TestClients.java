package test;
import clients.Client;

public class TestClients {
    public static void main(String[] args) {
    Client client1 = new Client( "Sean", "MOY", "6767676767", "1234567890", 2007);
    System.out.println("\nNom client1: " + client1.getNom() + "\n");
    Client client2 = new Client();
    System.out.println("\nNom client2: " + client2.getNom() + "\n");

    Client client3 = new Client(client1); // copie
    System.out.println(client3);
    System.out.println("Age : " + client1.calculerAge(2026));
    System.out.println("== : " + (client1 == client3));
    System.out.println("equals : " + client1.equals(client3));

    System.out.println("Nombre de clients crees: " + Client.getCompteurClients());
    }
}
