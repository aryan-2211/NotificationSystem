import logger.*;
import model.*;
import notification.*;
import service.*;


public class Main{
    public static void main(String[] args){
        String msg = "Hey there! I'm using whatsapp!";
        String recipient = "Paul";
        Channel channel = WHATSAPP;
        Priority priority = HIGH;

        NotificationModel model = new NotificationModel(msg, recipient, channel, priority);
        Notification n1 = new EmailNotification(model);
        Logger logger = new NotificationLogger(model);
        NotificationService service = new NotificationService(n1, logger);
        service.process(model);
    }
}