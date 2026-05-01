package notification;

public class PushNotification implements Notification{
    private NotificationModel data;

    public PushNotification(NotificationModel data){
        this.data = data;
    }

    public NotificationModel getData(){ return data; }

    public void send(){
        notificationQueue.add(data);
    }
}