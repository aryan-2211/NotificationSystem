package notification;
import model.NotificationModel;

public class SMSNotification implements Notification{
    @Override
    public void send(NotificationModel model){
        System.out.println("Sending SMS to " + model.getRecipient() +
                " | Message: " + model.getMsg());
    }
}