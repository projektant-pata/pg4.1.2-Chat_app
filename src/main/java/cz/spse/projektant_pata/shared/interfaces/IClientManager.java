package cz.spse.projektant_pata.shared.interfaces;

import cz.spse.projektant_pata.shared.user.AbstractText;
import cz.spse.projektant_pata.shared.user.Message;
import cz.spse.projektant_pata.shared.user.User;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface IClientManager extends Remote {
    void notify(AbstractText text) throws RemoteException;
    User getUser() throws RemoteException;
    User getUser(String name) throws RemoteException;

    void run() throws RemoteException;
    void sendMessage(Message message) throws RemoteException;
    List<User> getUsers() throws RemoteException;
    void close() throws RemoteException;
}
