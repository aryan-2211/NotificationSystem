import logger.*;
import model.*;
import notification.*;
import service.*;


public class Main{
    public static void main(String[] args){
        NotificationModel model = new NotificationModel(
                "Hey there! I'm using WhatsApp!",
                "Paul",
                Channel.EMAIL,
                Priority.HIGH
        );
        
        Notification notification = new EmailNotification();  // change here
        Logger logger = new NotificationLogger();

        NotificationService service = new NotificationService(notification, logger);

        service.process(model);
    }
}