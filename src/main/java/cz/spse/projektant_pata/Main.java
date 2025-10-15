package cz.spse.projektant_pata;


import cz.spse.projektant_pata.client.Client;
import cz.spse.projektant_pata.client.ClientManager;

import java.rmi.RemoteException;

public class Main {
    private Main(){

    }
    static void main() {
        Client client = new Client();
        client.run();
    }
}
