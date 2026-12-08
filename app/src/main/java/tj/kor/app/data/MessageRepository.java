package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Message;

public class MessageRepository {

    private static final List<Message> messages = new ArrayList<>();

    private MessageRepository() {
    }

    public static void sendMessage(Message message) {
        if (message != null) {
            messages.add(message);
        }
    }

    public static List<Message> getAllMessages() {
        return new ArrayList<>(messages);
    }

    public static List<Message> getChatMessages(String chatId) {
        List<Message> result = new ArrayList<>();

        if (chatId == null) return result;

        for (Message message : messages) {
            if (chatId.equals(message.getChatId())) {
                result.add(message);
            }
        }

        return result;
    }

    public static void markAsRead(String messageId) {
        if (messageId == null) return;

        for (Message message : messages) {
            if (messageId.equals(message.getId())) {
                message.setRead(true);
            }
        }
    }

    public static void clearMessages() {
        messages.clear();
    }

    public static int getMessageCount() {
        return messages.size();
    }
}
