package cz.spse.projektant_pata.server;

import cz.spse.projektant_pata.shared.interfaces.IClientManager;
import cz.spse.projektant_pata.shared.interfaces.IServerManager;
import cz.spse.projektant_pata.shared.user.*;

import java.rmi.RemoteException;
import java.rmi.server.RMIClientSocketFactory;
import java.rmi.server.RMIServerSocketFactory;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class ChatServerManager extends UnicastRemoteObject implements IServerManager {
    protected ChatServerManager(int port, RMIClientSocketFactory csf, RMIServerSocketFactory ssf) throws RemoteException {
        super(port, csf, ssf);
    }

    protected ChatServerManager(int port) throws RemoteException {
        super(port);
    }

    protected ChatServerManager() throws RemoteException {
        super();
    }

    List<IClientManager> clients = new ArrayList<>();
    UserRegister users = UserRegister.getSingleton();


    @Override
    public void sendMessage(Message message) throws RemoteException {
        notifyClients(message);
    }

    @Override
    public User getUser(String username){
        return users.findByUsername(username);
    }

    @Override
    public List<User> getUsers() throws RemoteException {
        return users.getAll();
    }

    @Override
    public void registerCallback(IClientManager manager) throws RemoteException {
        Notification notification = new Notification(manager.getUser(), (byte) 1);
        if (users.findByUsername(manager.getUser().username()) != null){
            IO.println("Uživatelské jméno je zabrané");
            return;
        }
        if(!users.addUser(manager.getUser())){
            IO.println("Nepodařilo se přidat uživatele");
            return;
        }
        clients.add(manager);
        notifyClients(notification);
    }

    @Override
    public void unregisterCallback(IClientManager manager) throws RemoteException {
        Notification notification = new Notification(manager.getUser(), (byte) 2);
        users.removeUser(manager.getUser());
        clients.remove(manager);
        notifyClients(notification);
    }

    private void notifyClients(AbstractText text) {
        if (text instanceof Message message) {
            if (message.getReceiver() != null) {
                IO.println(message.getTimestamp() + " "
                        + message.getSender().username()
                        + " => "
                        + message.getReceiver().username()
                        + ": "
                        + message.getContent());
                for (IClientManager c : clients) {
                    try {
                        if (c.getUser().username().equals(message.getReceiver().username())
                                || c.getUser().username().equals(message.getSender().username())) {
                            c.notify(message);
                        }
                    } catch (RemoteException e) {
                        IO.println("Nepodařilo se notifikovat klienty: " + e);
                    }
                }
                return;
            } else {
                IO.println(message.getTimestamp() + " "
                        + message.getSender().username() + ": "
                        + message.getContent());
            }
        }else if(text instanceof Notification notification)
            IO.println(notification.getTimestamp()
            + " SERVER: "
            + notification.getContent());

        for (IClientManager c : clients) {
            try {
                c.notify(text);
            } catch (RemoteException e) {
                IO.println("Nepodařilo se notifikovat klienty: " + e);
            }
        }
    }
}
