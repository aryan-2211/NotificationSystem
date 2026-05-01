package notification;
import model.*;

public class EmailNotification implements Notification{
    private NotificationModel data;

    public EmailNotification(NotificationModel data){
        this.data = data;
    }

    public NotificationModel getData(){ return data; }

    public void send(){
        notificationQueue.add(data);
    }
}