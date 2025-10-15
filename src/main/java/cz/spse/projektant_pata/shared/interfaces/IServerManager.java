package cz.spse.projektant_pata.shared.interfaces;

import cz.spse.projektant_pata.shared.user.Message;
import cz.spse.projektant_pata.shared.user.User;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface IServerManager extends Remote {
    void sendMessage(Message message) throws RemoteException;

    List<User> getUsers() throws RemoteException;
    User getUser(String username) throws RemoteException;

    void registerCallback(IClientManager manager) throws RemoteException;
    void unregisterCallback(IClientManager manager) throws RemoteException;
}