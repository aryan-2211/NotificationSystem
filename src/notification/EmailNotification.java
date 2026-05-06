package notification;
import model.*;

public class EmailNotification implements Notification{
    @Override
    public void send(NotificationModel model){
        System.out.println("Sending EMAIL to " + model.getRecipient() + " | Message: " + model.getMsg());
    }
}