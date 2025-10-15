package cz.spse.projektant_pata.view;


import cz.spse.projektant_pata.client.Client;
import cz.spse.projektant_pata.shared.user.Message;
import cz.spse.projektant_pata.shared.user.Notification;
import cz.spse.projektant_pata.shared.user.User;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import java.awt.*;
import java.util.List;

public class ClientView extends JDialog implements IClientView {
    Client client;

    final JTextPane chatArea = new JTextPane();
    final JTextPane notificationsArea = new JTextPane();
    final DefaultListModel<String> userListModel = new DefaultListModel<>();
    final JList<String> usersList = new JList<>(userListModel);
    final JTextField messageInput = new JTextField();
    final JButton sendButton = new JButton("Send");
    final JButton dcButton = new JButton("Disconnect");

    public ClientView(Client client) {
        this.client = client;

        setTitle("Chat Client");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setModal(true);
        setResizable(false);

        // setting chatArea
        chatArea.setBounds(25, 25, 420, 320);
        chatArea.setMargin(new Insets(6, 6, 6, 6));
        chatArea.setEditable(false);

        chatArea.setContentType("text/html");
        chatArea.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true);

        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatScroll.setBounds(25, 25, 420, 320);

        // setting usersList (JList now)
        usersList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        usersList.setFixedCellHeight(24);
        usersList.setFont(new Font("Dialog", Font.PLAIN, 14));

        JScrollPane usersScroll = new JScrollPane(usersList);
        usersScroll.setBounds(450, 25, 226, 160);

        //setting notificationsArea
        notificationsArea.setBounds(450, 190, 226, 155);
        notificationsArea.setMargin(new Insets(6, 6, 6, 6));
        notificationsArea.setEditable(false);

        notificationsArea.setContentType("text/html");
        notificationsArea.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true);

        JScrollPane notificationsScroll = new JScrollPane(notificationsArea);
        notificationsScroll.setBounds(450, 190, 226, 155);

        //setting messageInput
        messageInput.setBounds(0, 350, 400, 50);
        messageInput.setMargin(new Insets(6, 6, 6, 6));

        JScrollPane messageScroll = new JScrollPane(messageInput);
        messageScroll.setBounds(25, 350, 650, 50);

        // buttons
        sendButton.setBounds(575, 410, 100, 35);
        dcButton.setBounds(25, 410, 130, 35);

        add(chatScroll);
        add(usersScroll);
        add(notificationsScroll);
        add(messageScroll);
        add(sendButton);
        add(dcButton);

        sendButton.addActionListener(e -> sendMessage());
        dcButton.addActionListener(e -> close());

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                close();
            }
        });


    }


    @Override
    public void notifyMessage(Message message) {
        try {
            chatArea.getDocument().insertString(chatArea.getDocument().getLength(),
                    message.getTimestamp() + " "
                            + message.getSender().username() + ": "
                            + message.getContent()
                            + "\n", null);
        } catch (BadLocationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void notifyDM(Message message) {
        try {
            chatArea.getDocument().insertString(chatArea.getDocument().getLength(),
                    message.getTimestamp() + " "
                            + message.getSender().username()
                            + " => "
                            + message.getReceiver().username() + ": "
                            + message.getContent()
                            + "\n", null);
        } catch (BadLocationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void notifyNotification(Notification notification) {
        try {
            notificationsArea.getDocument().insertString(notificationsArea.getDocument().getLength(),
                    notification.getTimestamp() + " "
                            + notification.getContent()
                            + "\n", null);
            refreshUsers();
        } catch (BadLocationException e) {
            throw new RuntimeException(e);
        }
    }

    private void refreshUsers(){
        userListModel.clear();
        userListModel.addElement("@všichni");

        for(User user : client.getUsers()){
            userListModel.addElement(user.username());
        }
    }

    @Override
    public void sendMessage() {
        String text = messageInput.getText();

        if (text.isEmpty())
            return;

        if (usersList.getSelectedValue() == null || usersList.getSelectedValue().equals("@všichni"))
            client.sendMessage(new Message(client.getUser(), null, text));
        else
            client.sendMessage(new Message(client.getUser(), client.getUser(usersList.getSelectedValue()), text));
    }

    @Override
    public void run() {
        this.setVisible(true);
    }

    @Override
    public void close() {
        this.client.close();
        this.dispose();
    }
}