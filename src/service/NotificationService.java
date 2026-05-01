package service;
import model.*;

public class NotificationService{
    NotificationModel model;
    Logger logger;

    public NotificationService(NotificationModel model, Logger logger){
        this.model = model;
        this.logger = logger;
    }

    public process(NotificationModel model){
        System.out.println("Processing notification...");
        Logger logger = new NotificationLogger(model);
        logger.log();
        System.out.println("Processing Complete");
    }
}