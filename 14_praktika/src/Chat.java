import java.util.ArrayList;
import java.util.List;

interface Mediator {
    void sendMessage(String message, User user);
    void addUser(User user);
}

class ChatRoom implements Mediator {
    public static void showMessage(String user, String message) {
        System.out.println(user + ": " + message);
    }

    private List<User> users = new ArrayList<>();

    @Override
    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String message, User user) {
        showMessage(user.getName(), message);
        for (User u : users) {
            // Не отправляем сообщение отправителю
            if (u != user) {
                u.receive(message);
            }
        }
    }
}

class ChatUser extends User {
    public ChatUser(Mediator mediator, String name) {
        super(mediator, name);
    }

    @Override
    public void send(String message) {
        mediator.sendMessage(message, this);
    }

    @Override
    public void receive(String message) {
        System.out.println(name + " получил: " + message);
    }
}
