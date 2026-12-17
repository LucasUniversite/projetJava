import client.Client;
import etablissement.Etablissement;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {
    public static void main() {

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

        System.out.println(station);
    }
}