package etablissement;

import client.Client;
import prestation.PrestationExpress;
import prestation.PrestationSale;
import prestation.PrestationTresSale;
import rendezvous.RendezVous;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Etablissement {

    private String nom;
    private int nbClients;
    private Client[] clients;
    private RendezVous[][] planning;
    private Scanner sc = new Scanner(System.in);

    public Etablissement(String nom) {
        this.nom = nom;
        this.nbClients = 0;
        this.clients = new Client[100];
        this.planning = new RendezVous[16][7];
    }

    private LocalTime heure(int ligne) {
        return LocalTime.of(10, 0).plusMinutes(30 * ligne);
    }

    private int colonne(LocalDate jour) {
        return (int) LocalDate.now().until(jour, ChronoUnit.DAYS) - 1;
    }

    private boolean ouvert(LocalDate jour) {
        int j = colonne(jour);
        return j >= 0 && j < 7 && jour.getDayOfWeek() != DayOfWeek.MONDAY;
    }
@Override
public String toString() {
    String resultat = "Etablissement : " + nom + "\n";
    resultat += "Nombre de clients : " + nbClients + "\n";

    for (int i = 0; i < nbClients; i++) {
        resultat += clients[i] + "\n";
    }

    resultat += "Planning des rendez-vous :\n";

    for (int i = 0; i < planning.length; i++) {
        for (int j = 0; j < planning[i].length; j++) {
            if (planning[i][j] != null) {
                resultat += "Jour " + (j + 1)
                        + ", creneau " + (i + 1)
                        + " : " + planning[i][j] + "\n";
            }
        }
    }

    return resultat;
}

public Client rechercher(String nom, String telephone) {

    for (int i = 0; i < nbClients; i++) {

        if (clients[i].getNom().equalsIgnoreCase(nom)
                && clients[i].getTelephone().equals(telephone)) {

            return clients[i];
        }
    }

    return null;
}

    public LocalDateTime rechercher(LocalDate jour) {
        if (!ouvert(jour)) {
            System.out.println("Jour indisponible");
            return null;
        }
        int j = colonne(jour);
        int nbLibres = 0;
        for (int i = 0; i < 16; i++) {
            if (planning[i][j] == null) {
                System.out.println(i + " : " + heure(i));
                nbLibres++;
            }
        }
        if (nbLibres == 0) {
            System.out.println("Journee complete");
            return null;
        }
        int choix;
        do {
            System.out.print("Numero du creneau : ");
            choix = sc.nextInt();
        } while (choix < 0 || choix >= 16 || planning[choix][j] != null);
        return LocalDateTime.of(jour, heure(choix));
    }
    public LocalDateTime rechercher(LocalTime h) {
        int i = (h.getHour() - 10) * 2 + h.getMinute() / 30;
        if (i < 0 || i >= 16 || !heure(i).equals(h)) {
            System.out.println("Heure invalide");
            return null;
        }
        int nbLibres = 0;
        for (int j = 0; j < 7; j++) {
            LocalDate jour = LocalDate.now().plusDays(j + 1);
            if (ouvert(jour) && planning[i][j] == null) {
                System.out.println(j + " : " + jour);
                nbLibres++;
            }
        }
        if (nbLibres == 0) {
            System.out.println("Aucun jour libre");
            return null;
        }
        int choix;
        do {
            System.out.print("Numero du jour : ");
            choix = sc.nextInt();
        } while (choix < 0 || choix >= 7 || planning[i][choix] != null
                || !ouvert(LocalDate.now().plusDays(choix + 1)));
        return LocalDateTime.of(LocalDate.now().plusDays(choix + 1), h);
    }


public Client ajouter(String nom, String telephone) {
    return ajouter(nom, telephone, null);
}





public Client ajouter(String nom, String telephone, String adresse) {

    if (nbClients == clients.length) {
        return null;
    }

    Client nouveau = new Client(nbClients + 1, nom, telephone, adresse);

    int i = nbClients - 1;

    while (i >= 0 && clients[i].placerApres(nouveau)) {
        clients[i + 1] = clients[i];
        i--;
    }

    clients[i + 1] = nouveau;

    nbClients++;

    return nouveau;
}

    public RendezVous ajouter(Client c, LocalDateTime creneau, String categorie, boolean interieur) {
        return placer(new RendezVous(c, new PrestationExpress(categorie, interieur)), creneau);
    }

    public RendezVous ajouter(Client c, LocalDateTime creneau, String categorie) {
        return placer(new RendezVous(c, new PrestationSale(categorie)), creneau);
    }

    public RendezVous ajouter(Client c, LocalDateTime creneau, String categorie, int salissure) {
        return placer(new RendezVous(c, new PrestationTresSale(categorie, salissure)), creneau);
    }

    private RendezVous placer(RendezVous rdv, LocalDateTime creneau) {
        int i = (creneau.getHour() - 10) * 2 + creneau.getMinute() / 30;
        int j = colonne(creneau.toLocalDate());
        planning[i][j] = rdv;
        return rdv;
    }
}