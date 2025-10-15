package cz.spse.projektant_pata.client;

import cz.spse.projektant_pata.shared.interfaces.*;
import cz.spse.projektant_pata.shared.user.*;
import cz.spse.projektant_pata.view.LoginForm;

import java.net.MalformedURLException;
import java.rmi.*;
import java.rmi.server.*;
import java.util.List;

public class ClientManager extends UnicastRemoteObject implements IClientManager {
    protected ClientManager(int port, RMIClientSocketFactory csf, RMIServerSocketFactory ssf) throws RemoteException {
        super(port, csf, ssf);
    }
    protected ClientManager(int port) throws RemoteException {
        super(port);
    }
    public ClientManager() throws RemoteException {
    }

    User user;
    IServerManager chatServerManager;
    Client client;

    public ClientManager(Client client) throws RemoteException {
        this.client = client;
    }

    public void run() throws RemoteException {
        try {
            chatServerManager = (IServerManager) Naming.lookup("rmi://localhost:1234/chatServer");
        } catch (NotBoundException | MalformedURLException | RemoteException e) {
            IO.println("Nepodařilo se spojit se serverem: " + e);
            return;
        }

        LoginForm loginForm = new LoginForm();
        loginForm.setVisible(true);
        this.user = new User(loginForm.getUsername());

        chatServerManager.registerCallback(this);
    }

    @Override
    public void notify(AbstractText text) throws RemoteException {
        client.notify(text);
        if (text instanceof Notification notification)
            IO.println(notification.getTimestamp() + " "
                    + getColor(notification.getColor())
                    + notification.getContent()
                    + getColor("reset"));
        else if (text instanceof Message message) {
            if (message.getReceiver() != null) {
                IO.println(message.getTimestamp() + " "
                        + message.getSender().username()
                        + " => "
                        + message.getReceiver().username()
                        + ": "
                        + message.getContent());
            } else {
                IO.println(message.getTimestamp() + " "
                        + message.getSender().username() + ": "
                        + message.getContent());
            }
        }
    }

    @Override
    public User getUser() throws RemoteException {
        return user;
    }

    @Override
    public User getUser(String name) throws RemoteException {
        return chatServerManager.getUser(name);
    }

    @Override
    public void sendMessage(Message message) throws RemoteException{
        chatServerManager.sendMessage(message);
    }

    @Override
    public List<User> getUsers() throws RemoteException {
        return chatServerManager.getUsers();
    }

    @Override
    public void close() throws RemoteException {
        chatServerManager.unregisterCallback(this);
        chatServerManager = null;
        client = null;
    }


    private String getColor(String color) {
        return switch (color) {
            case "green" -> "\u001B[32m";
            case "red" -> "\u001B[31m";
            default -> "\u001B[0m";
        };
    }
}
