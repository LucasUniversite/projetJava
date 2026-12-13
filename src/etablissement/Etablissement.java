package etablissement;

import client.Client;
import rendezvous.RendezVous;

public class Etablissement {

    private String nom;
    private int nbClients;
    private Client[] clients;
    private RendezVous[][] planning;

    public Etablissement(String nom) {
        this.nom = nom;
        this.nbClients = 0;
        this.clients = new Client[100];
        this.planning = new RendezVous[16][7];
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



}