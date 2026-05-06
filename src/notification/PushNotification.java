package notification;
import model.NotificationModel;

public class PushNotification implements Notification{
    @Override
    public void send(NotificationModel model){
        System.out.println("Sending PUSH notification to " + model.getRecipient() +
                " | Message: " + model.getMsg());
    }
}