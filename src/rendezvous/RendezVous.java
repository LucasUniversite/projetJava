package rendezvous;

import client.Client;
import prestation.Prestation;

public class RendezVous {
    private Client client;
    private Prestation prestation;
    private double prix;

    public RendezVous(Client client, Prestation prestation) {
        this.client = client;
        this.prestation = prestation;
        this.prix = prestation.nettoyage();
    }

    public String toString() {
        return "Rendez-vous : " + client + ", " + prestation + " - " + prix + "€";
    }
}
