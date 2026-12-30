package etablissement;

import client.Client;
import prestation.Prestation;
import prestation.PrestationExpress;
import prestation.PrestationSale;
import prestation.PrestationTresSale;
import rendezvous.RendezVous;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Etablissement {

    private String nom;
    private int nbClients;
    private Client[] clients;
    private RendezVous[][] planning;
    private Scanner sc = new Scanner(System.in).useDelimiter("\\R");

    public Etablissement(String nom) {
        this.nom = nom;
        this.nbClients = 0;
        this.clients = new Client[100];
        this.planning = new RendezVous[16][7];
    }

    // Redemande la saisie tant que ce n'est pas un entier entre min et max
    private int lireEntier(int min, int max) {
        while (true) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                if (n >= min && n <= max) {
                    return n;
                }
            } else {
                sc.next();
            }
            System.out.println("Saisie invalide, entrer un nombre entre " + min + " et " + max + " : ");
        }
    }

    private String lireLigne() {
        return sc.next().trim();
    }

    // Le texte ne doit pas etre vide ni contenir ":", qui separe les informations dans les fichiers
    private String lireTexte() {
        String texte = lireLigne();
        while (texte.isEmpty() || texte.contains(":")) {
            System.out.println("Saisie invalide, entrer un texte non vide et sans \":\" : ");
            texte = lireLigne();
        }
        return texte;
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
            choix = lireEntier(0, 15);
        } while (planning[choix][j] != null);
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
                choix = lireEntier(0, 6);
            } while (planning[i][choix] != null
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

        // Numero suivant le plus grand numero deja utilise
        int numero = 1;
        for (int k = 0; k < nbClients; k++) {
            if (clients[k].getNumClient() >= numero) {
                numero = clients[k].getNumClient() + 1;
            }
        }

        Client nouveau = new Client(numero, nom, telephone, adresse);
        inserer(nouveau);
        return nouveau;
    }

    // Insere un client dans le tableau en respectant l'ordre alphabetique
    private void inserer(Client nouveau) {

        int i = nbClients - 1;

        while (i >= 0 && clients[i].placerApres(nouveau)) {
            clients[i + 1] = clients[i];
            i--;
        }

        clients[i + 1] = nouveau;

        nbClients++;
    }

    public RendezVous ajouter(Client c, LocalDateTime creneau, String categorie, boolean interieur) {
        return placer(new RendezVous(c, new PrestationExpress(categorie, interieur), creneau), creneau);
    }

    public RendezVous ajouter(Client c, LocalDateTime creneau, String categorie) {
        return placer(new RendezVous(c, new PrestationSale(categorie), creneau), creneau);
    }

    public RendezVous ajouter(Client c, LocalDateTime creneau, String categorie, int salissure) {
        return placer(new RendezVous(c, new PrestationTresSale(categorie, salissure), creneau), creneau);
    }

    private RendezVous placer(RendezVous rdv, LocalDateTime creneau) {
        int i = (creneau.getHour() - 10) * 2 + creneau.getMinute() / 30;
        int j = colonne(creneau.toLocalDate());
        planning[i][j] = rdv;
        return rdv;
    }

    // Affiche le planning des rendez-vous d'un jour donne
    public void afficher(LocalDate jour) {
        if (!ouvert(jour)) {
            System.out.println("Jour indisponible : " + jour);
            return;
        }
        System.out.println("Planning du " + jour + " :");
        int j = colonne(jour);
        boolean trouve = false;
        for (int i = 0; i < planning.length; i++) {
            if (planning[i][j] != null) {
                System.out.println(heure(i) + " : " + planning[i][j]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun rendez-vous");
        }
    }

    // Affiche le(s) client(s) correspondant a un nom ou a un numero de telephone
    public void afficher(String nomOuTelephone) {
        System.out.println("Client(s) correspondant a " + nomOuTelephone + " :");
        boolean trouve = false;
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNom().equalsIgnoreCase(nomOuTelephone)
                    || clients[i].getTelephone().equals(nomOuTelephone)) {
                System.out.println(clients[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun client");
        }
    }

    // Affiche le(s) rendez-vous pris par le client dont le numero est donne
    public void afficher(int numClient) {
        System.out.println("Rendez-vous du client numero " + numClient + " :");
        boolean trouve = false;
        for (int j = 0; j < 7; j++) {
            for (int i = 0; i < planning.length; i++) {
                if (planning[i][j] != null
                        && planning[i][j].getClient().getNumClient() == numClient) {
                    System.out.println(LocalDate.now().plusDays(j + 1) + " " + heure(i)
                            + " : " + planning[i][j]);
                    trouve = true;
                }
            }
        }
        if (!trouve) {
            System.out.println("Aucun rendez-vous");
        }
    }

    public void planifier() {
        System.out.println("Veuillez saisir votre nom: ");
        String nomClient = lireTexte();
        System.out.println("Veuillez saisir votre numero: ");
        String numClient = lireTexte();
        Client client = rechercher(nomClient, numClient);
        if (client == null) {
            client = ajouter(nomClient, numClient);
        }
        if (client == null) {
            System.out.println("Impossible d'ajouter un nouveau client");
            return;
        }
        LocalDateTime creneau = null;
        while (creneau == null) {
            System.out.println("Choisir par jour (1) ou par heure (2)");
            int mode = lireEntier(1, 2);

            if (mode == 1) {
                System.out.println("Dans combien de jours (1 a 7) ? ");
                int n = lireEntier(1, 7);
                creneau = rechercher(LocalDate.now().plusDays(n));
            } else {
                System.out.println("Heure souhaitee (ex : 14:30) : ");
                try {
                    creneau = rechercher(LocalTime.parse(lireLigne()));
                } catch (DateTimeParseException e) {
                    System.out.println("Format invalide, saisir l'heure sous la forme HH:mm");
                }
            }
        }
        System.out.println("Veuillez saisir la categorie de votre vehicule " +
                "(A : citadines, B : berlines, C : monospaces et 4x4):");
        String categorieVehicule = lireLigne().toUpperCase();
        while (!categorieVehicule.equals("A") && !categorieVehicule.equals("B")
                && !categorieVehicule.equals("C")) {
            System.out.println("Categorie invalide, saisir A, B ou C : ");
            categorieVehicule = lireLigne().toUpperCase();
        }

        System.out.println("Choisir entre prestation Express (1), Sale (2) ou Tres Sale (3)");
        int mode = lireEntier(1, 3);

        RendezVous rdv;
        if (mode == 1){
            System.out.println("Souhaitez-vous nettoyer l'interieur ? (1: oui, 0: non)");
            int nettoyerInterieur = lireEntier(0, 1);
            rdv = ajouter(client, creneau, categorieVehicule, nettoyerInterieur==1);

        } else if (mode == 2){
            rdv = ajouter(client, creneau, categorieVehicule);

        } else {
            System.out.println("Veuillez saisir votre type de salissure (1 : taches de nourriture, 2 : taches de boue, 3 : taches de\n" +
                    "transpiration, 4 : taches de graisse)");
            int typeDeSalissure = lireEntier(1, 4);
            rdv = ajouter(client, creneau, categorieVehicule, typeDeSalissure);
        }

        System.out.println("Votre rendez-vous a été planifié !\n" + rdv);

    }

    // Sauvegarde tous les clients (le fichier est reecrit entierement)
    public void versFichierClients(String nomFichier) throws IOException {
        try (FileWriter fichier = new FileWriter(nomFichier)) {
            for (int i = 0; i < nbClients; i++) {
                fichier.write(clients[i].versFichier() + "\n");
            }
        }
    }

    // Charge tous les clients
    public void depuisFichierClients(String nomFichier) throws IOException {
        if (!new File(nomFichier).exists()) {
            return; // premier lancement : rien a charger
        }
        try (BufferedReader fichier = new BufferedReader(new FileReader(nomFichier))) {
            String ligne = fichier.readLine();
            while (ligne != null) {
                if (nbClients == clients.length) {
                    throw new IOException("Trop de clients dans " + nomFichier);
                }
                String[] infos = ligne.trim().split(" : ");
                int numero = Integer.parseInt(infos[0]);
                if (infos.length == 4) {
                    inserer(new Client(numero, infos[1], infos[2], infos[3]));
                } else {
                    inserer(new Client(numero, infos[1], infos[2]));
                }
                ligne = fichier.readLine();
            }
        }
    }

    // Ajoute les nouveaux rendez-vous a la fin du fichier, sans toucher aux anciens
    public void versFichierRDV(String nomFichier) throws IOException {
        boolean retourLigne = manqueRetourLigne(nomFichier);
        try (FileWriter fichier = new FileWriter(nomFichier, true)) {
            for (int j = 0; j < 7; j++) {
                for (int i = 0; i < planning.length; i++) {
                    RendezVous rdv = planning[i][j];
                    if (rdv != null && !rdv.estEnregistre()) {
                        if (retourLigne) {
                            fichier.write("\n");
                            retourLigne = false;
                        }
                        fichier.write(rdv.versFichier() + "\n");
                        rdv.setEnregistre(true);
                    }
                }
            }
        }
    }

    // Vrai si la derniere ligne du fichier n'est pas terminee par un retour a la ligne
    private boolean manqueRetourLigne(String nomFichier) throws IOException {
        if (!new File(nomFichier).exists()) {
            return false;
        }
        int dernier = '\n';
        try (BufferedReader fichier = new BufferedReader(new FileReader(nomFichier))) {
            int c = fichier.read();
            while (c != -1) {
                dernier = c;
                c = fichier.read();
            }
        }
        return dernier != '\n';
    }

    // Charge les rendez-vous des 7 jours suivants (les clients doivent deja etre charges)
    public void depuisFichierRDV(String nomFichier) throws IOException {
        if (!new File(nomFichier).exists()) {
            return; // premier lancement : rien a charger
        }
        try (BufferedReader fichier = new BufferedReader(new FileReader(nomFichier))) {
            String ligne = fichier.readLine();
            while (ligne != null) {
                // Un rendez-vous occupe trois lignes : creneau, numero du client, prestation
                LocalDateTime creneau = LocalDateTime.parse(ligne.trim());
                int numClient = Integer.parseInt(fichier.readLine().trim());
                String[] infos = fichier.readLine().trim().split(" : ");

                Client client = rechercher(numClient);
                if (client != null && dansPlanning(creneau)) {
                    RendezVous rdv;
                    if (infos.length == 2) {
                        rdv = ajouter(client, creneau, infos[0]);
                    } else if (infos[1].equals("true") || infos[1].equals("false")) {
                        rdv = ajouter(client, creneau, infos[0], infos[1].equals("true"));
                    } else {
                        rdv = ajouter(client, creneau, infos[0], Integer.parseInt(infos[1]));
                    }
                    rdv.setEnregistre(true);
                }
                ligne = fichier.readLine();
            }
        }
    }

    // Vrai si le creneau est dans les 7 jours suivants et pendant les heures d'ouverture
    private boolean dansPlanning(LocalDateTime creneau) {
        int i = (creneau.getHour() - 10) * 2 + creneau.getMinute() / 30;
        return ouvert(creneau.toLocalDate()) && i >= 0 && i < 16;
    }

    private Client rechercher(int numClient) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumClient() == numClient) {
                return clients[i];
            }
        }
        return null;
    }

}
