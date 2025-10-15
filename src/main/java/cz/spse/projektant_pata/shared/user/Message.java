package cz.spse.projektant_pata.shared.user;

public class Message extends AbstractText{
    User sender;
    User receiver;

    public Message(User sender, User receiver, String content) {
        super(content);
        this.sender = sender;
        this.receiver = receiver;
    }

    public User getSender() {
        return sender;
    }
    public User getReceiver() {
        return receiver;
    }
}
