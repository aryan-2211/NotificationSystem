package service;
import notification.Notification;
import logger.Logger;
import model.NotificationModel;

public class NotificationService{
    Notification notification;
    Logger logger;

    public NotificationService(Notification notification, Logger logger){
        this.notification = notification;
        this.logger = logger;
    }

    public void process(NotificationModel model){
        System.out.println("Processing notification...");
        notification.send(model);
        logger.log(model);
        System.out.println("Processing Complete");
    }
}