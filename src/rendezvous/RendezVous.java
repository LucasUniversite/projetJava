package rendezvous;

import client.Client;
import prestation.Prestation;

import java.time.LocalDateTime;

public class RendezVous {
    private Client client;
    private Prestation prestation;
    private double prix;
    private LocalDateTime creneau;
    private boolean enregistre; // true si le rendez-vous est deja dans le fichier

    public RendezVous(Client client, Prestation prestation, LocalDateTime creneau) {
        this.client = client;
        this.prestation = prestation;
        this.prix = prestation.nettoyage();
        this.creneau = creneau;
        this.enregistre = false;
    }

    public Client getClient() {
        return client;
    }

    public boolean estEnregistre() {
        return enregistre;
    }

    public void setEnregistre(boolean enregistre) {
        this.enregistre = enregistre;
    }

    public String versFichier() {
        return creneau + "\n" + client.getNumClient() + "\n" + prestation.versFichier();
    }

    public String toString() {
        return "Rendez-vous : " + client + ", " + prestation + " - " + prix + "€";
    }
}
