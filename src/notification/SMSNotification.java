package notification;

public class SMSNotification implements Notification{
    private NotificationModel data;

    public SMSNotification(NotificationModel data){
        this.data = data;
    }

    public NotificationModel getData(){ return data; }

    public void send(){
        notificationQueue.add(data);
    }
}