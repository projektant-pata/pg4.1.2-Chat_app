package cz.spse.projektant_pata.shared.user;

public class Notification extends AbstractText {
    User user;
    String color;


    public Notification(User user, byte status) {
        super("");
        this.user = user;
        switch (status) {
            case 1:
                this.content = user.username() + " has joined the chat";
                this.color = "green";
                break;
            case 2:
                this.content = user.username() + " has left the chat";
                this.color = "red";
                break;
            default:
                throw new RuntimeException();

        }
    }

    public Notification(User user, String content) {
        super(content);
        this.user = user;
        this.color = "blaack";

    }

    public User getUser() {
        return user;
    }

    public String getColor() {
        return color;
    }
}
