package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Notification;

public class NotificationRepository {

    private static final List<Notification> notifications =
            new ArrayList<>();

    private NotificationRepository() {
    }

    public static void addNotification(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public static List<Notification> getAllNotifications() {
        return new ArrayList<>(notifications);
    }

    public static List<Notification> getUserNotifications(String userId) {
        List<Notification> result = new ArrayList<>();

        if (userId == null) return result;

        for (Notification notification : notifications) {
            if (userId.equals(notification.getUserId())) {
                result.add(notification);
            }
        }

        return result;
    }

    public static void markAsRead(String notificationId) {
        if (notificationId == null) return;

        for (Notification notification : notifications) {
            if (notificationId.equals(notification.getId())) {
                notification.setRead(true);
            }
        }
    }

    public static void clearNotifications() {
        notifications.clear();
    }

    public static int getNotificationCount() {
        return notifications.size();
    }
}
