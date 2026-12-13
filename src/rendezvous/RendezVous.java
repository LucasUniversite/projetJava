package rendezvous;

import client.Client;
import prestation.Prestation;

public class RendezVous {
    private Client client;
    private Prestation prestation;
    private double prix;

    public RendezVous(Client client, Prestation prestation, double prix) {
        this.client = client;
        this.prestation = prestation;
        this.prix = prix;
    }

    public String toString() {
        return "Rendez-vous : " + client + ", " + prestation + " - " + prix + "€";
    }
}
