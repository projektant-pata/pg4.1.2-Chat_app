package cz.spse.projektant_pata.client;

import cz.spse.projektant_pata.shared.interfaces.IClientManager;
import cz.spse.projektant_pata.shared.user.*;
import cz.spse.projektant_pata.view.ClientView;
import cz.spse.projektant_pata.view.IClientView;

import java.rmi.RemoteException;
import java.util.List;

public class Client {
    static IClientManager manager;
    static IClientView view;

    public Client() {
        try {
            manager = new ClientManager(this);
            view = new ClientView(this);
        } catch (RemoteException e) {
            IO.println("Chyba při spuštění klienta: " + e.getMessage());
        }

    }

    public void run() {
        try {
            manager.run();
            view.run();
        } catch (RemoteException e) {
            IO.println("Chyba při spuštění klienta: " + e.getMessage());
        }
    }

    public void notify(AbstractText text) {
        if (text instanceof Notification notification)
            view.notifyNotification(notification);
        else if (text instanceof Message message) {
            if (message.getReceiver() != null)
                view.notifyDM(message);
            else
                view.notifyMessage(message);

        }
    }

    public void sendMessage(Message message) {
        try {
            manager.sendMessage(message);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    public User getUser(){
        try {
            return manager.getUser();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    public User getUser(String name){
        try {
            return manager.getUser(name);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    public List<User> getUsers(){
        try {
            return manager.getUsers();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    public void close(){
        try {
            manager.close();
            manager = null;
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }


    static void main() {
        Client client = new Client();
        client.run();
    }
}