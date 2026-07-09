package storage;

import model.Message;

import java.util.ArrayList;
import java.util.List;

public class MessageStorage {

    private static final List<Message> messages = new ArrayList<>();

    private static long nextId = 0;

    public static List <Message> findAll () {
        return messages;
    }

    public static Message save (String author, String text) {
        Message message =  new Message(nextId++, author, text);
        messages.add(message);
        return message;
    }

    public static void delete (Long id) {
        messages.removeIf(message -> message.getId().equals(id));
    }

    public static void clearAll () {
        messages.clear();
    }
}
