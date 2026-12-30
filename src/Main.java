
import etablissement.Etablissement;
import java.io.IOException;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) throws IOException {

        Etablissement station = new Etablissement("Station de lavage");

        station.depuisFichierClients("clients.txt");
        station.depuisFichierRDV("rendezvous.txt");

        int choix;

        do {
            System.out.println("\n=== STATION DE LAVAGE ===");
            System.out.println("1. Planifier un rendez-vous");
            System.out.println("2. Afficher le planning d'un jour");
            System.out.println("3. Rechercher un client");
            System.out.println("4. Afficher les rendez-vous d'un client");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = station.lireEntier(0, 4);

            switch (choix) {

                case 1:
                    station.planifier();
                    break;

                case 2:
                    System.out.println("Dans combien de jours (1 a 7) ?");
                    int jour = station.lireEntier(1, 7);
                    station.afficher(LocalDate.now().plusDays(jour));
                    break;

                case 3:
                    System.out.println("Entrer un nom ou un numero de telephone :");
                    String recherche = station.lireTexte();
                    station.afficher(recherche);
                    break;

                case 4:
                    System.out.println("Entrer le numero du client :");
                    int numero = station.lireEntier(1, Integer.MAX_VALUE);
                    station.afficher(numero);
                    break;

                case 0:
                    station.versFichierClients("clients.txt");
                    station.versFichierRDV("rendezvous.txt");

                    System.out.println("Donnees sauvegardees.");
                    System.out.println("Fermeture de l'application.");
                    break;
            }

        } while (choix != 0);
    }

}
