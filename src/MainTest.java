import client.Client;
import etablissement.Etablissement;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import prestation.PrestationExpress;
import prestation.PrestationSale;
import prestation.PrestationTresSale;

public class MainTest {
    public static void main() throws IOException {

        // Point 1 : creation des clients
        Client client1 = new Client(1, "Lucas", "0123456789", "revault@gmail.com");
        Client client2 = new Client(2, "Loïc", "0987654321");

        System.out.println(client1);
        System.out.println(client2);

        // Point 2 : creation de l'etablissement
        Etablissement station = new Etablissement("Station de lavage");
        System.out.println(station);

        // Point 3.a : recherche dans un tableau vide
        System.out.println(station.rechercher("Lucas", "0123456789"));

        // Point 3.b : comparaison des clients
        System.out.println(client1.placerApres(client2));
        System.out.println(client2.placerApres(client1));

        // Point 3.c : ajout des clients
        station.ajouter("Martin", "0611111111");
        station.ajouter("Dupont", "0622222222", "dupont@example.com");
        station.ajouter("Bernard", "0633333333");

        System.out.println(station);

        // Recherche d'un client existant
        System.out.println(station.rechercher("Dupont", "0622222222"));

        // Recherche d'un client inexistant
        System.out.println(station.rechercher("Durand", "0600000000"));


        LocalDate demain = LocalDate.now().plusDays(1);
        if (demain.getDayOfWeek() == DayOfWeek.MONDAY) demain = demain.plusDays(1);

        Client c = station.rechercher("Dupont", "0622222222");

        LocalDateTime creneau = station.rechercher(demain);
        System.out.println(station.ajouter(c, creneau, "A", true));

        creneau = station.rechercher(LocalTime.of(14, 0));
        System.out.println(station.ajouter(c, creneau, "B"));

        creneau = station.rechercher(LocalTime.of(15, 0));
        System.out.println(station.ajouter(c, creneau, "A", 3));

        // Planification interactive d'un rendez-vous
        station.planifier();

        System.out.println(station);

        // Affichages : planning d'un jour, clients par nom ou telephone, rendez-vous d'un client
        station.afficher(demain);
        station.afficher("Dupont");
        station.afficher("0633333333");
        station.afficher(2);

        // Exercice 3.a : versFichier des clients et des prestations
        System.out.println("\n--- 3.a : versFichier ---");
        System.out.println(client1.versFichier());
        System.out.println(client2.versFichier());
        System.out.println(new PrestationExpress("A", true).versFichier());
        System.out.println(new PrestationSale("B").versFichier());
        System.out.println(new PrestationTresSale("A", 3).versFichier());

        // Fichiers de test : celui des rendez-vous contient deja un ancien rendez-vous
        String fichierClients = "clients_test.txt";
        String fichierRDV = "rendezvous_test.txt";
        try (FileWriter fichier = new FileWriter(fichierRDV)) {
            fichier.write("2024-08-12T10:00\n2\nA : true : 60\n");
        }

        // Exercice 3.b : sauvegarde des clients
        System.out.println("\n--- 3.b : fichier des clients ---");
        station.versFichierClients(fichierClients);
        afficherFichier(fichierClients);

        // Exercice 3.c : ajout des nouveaux rendez-vous a la suite de l'ancien
        System.out.println("\n--- 3.c : fichier des rendez-vous ---");
        station.versFichierRDV(fichierRDV);
        station.versFichierRDV(fichierRDV); // le deuxieme appel ne doit rien ajouter
        afficherFichier(fichierRDV);

        // Chargement dans un nouvel etablissement : memes clients et memes rendez-vous,
        // sans celui de 2024 qui n'est pas dans les 7 jours suivants
        System.out.println("\n--- 3.b et 3.c : chargement ---");
        Etablissement copie = new Etablissement("Copie chargee depuis les fichiers");
        copie.depuisFichierClients(fichierClients);
        copie.depuisFichierRDV(fichierRDV);
        System.out.println(copie);
    }

    private static void afficherFichier(String nomFichier) throws IOException {
        try (BufferedReader fichier = new BufferedReader(new FileReader(nomFichier))) {
            String ligne = fichier.readLine();
            while (ligne != null) {
                System.out.println(ligne);
                ligne = fichier.readLine();
            }
        }
    }
}
