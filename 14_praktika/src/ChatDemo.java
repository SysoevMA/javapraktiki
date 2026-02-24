public class ChatDemo {
    public static void main(String[] args) {
        Mediator chatRoom = new ChatRoom();

        User user1 = new ChatUser(chatRoom, "Илья");
        User user2 = new ChatUser(chatRoom, "Настя");
        User user3 = new ChatUser(chatRoom, "Ваня");

        chatRoom.addUser(user1);
        chatRoom.addUser(user2);
        chatRoom.addUser(user3);

        user1.send("1_тест");
        user2.send("2_тест");
        user3.send("3_тест");
    }
}