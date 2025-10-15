package cz.spse.projektant_pata.view;

import cz.spse.projektant_pata.shared.user.*;

public interface IClientView {
     void notifyMessage(Message message);
     void notifyDM(Message message);
     void notifyNotification(Notification notification);

     void sendMessage();
    
     void run();
     void close();
}
