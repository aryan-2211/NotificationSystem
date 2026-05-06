package notification;
import model.NotificationModel;

public interface Notification {
    void send(NotificationModel model);
}