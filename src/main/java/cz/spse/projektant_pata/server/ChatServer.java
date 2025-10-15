package cz.spse.projektant_pata.server;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public record ChatServer(int port) {

    void run() {
        try {
            LocateRegistry.createRegistry(port).rebind("chatServer", new ChatServerManager());
            IO.println("Server is running on port " + port +"!");

        } catch (RemoteException e) {
            IO.println("Chyba při spuštění serveru: " + e.getMessage());
        }
    }

    static void main() {
        new ChatServer(1234).run();
    }
}
