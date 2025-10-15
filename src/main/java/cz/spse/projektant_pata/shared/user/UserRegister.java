package cz.spse.projektant_pata.shared.user;

import java.util.ArrayList;
import java.util.List;

public class UserRegister {
    private static UserRegister singleton;
    private static List<User> users;

    private UserRegister() {

    }

    public static synchronized UserRegister getSingleton(){
        if (singleton == null){
            singleton = new UserRegister();
            users = new ArrayList<>();
        }

        return singleton;
    }

    public synchronized boolean addUser(User user){
        return users.add(user);
    }
    public synchronized boolean removeUser(User user){
        return users.remove(user);
    }
    public synchronized User findByUsername(String username) {
        return users.stream()
                .filter(u -> u.username().equals(username))
                .findFirst()
                .orElse(null);
    }

    public synchronized List<User> getAll(){
        return users;
    }
}
