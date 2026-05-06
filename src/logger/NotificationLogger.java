package logger;
import model.*;

public class NotificationLogger implements Logger{
    @Override
    public void log(NotificationModel model){
        String prefix = model.getPriority() == Priority.HIGH ? "URGENT: " : "";

        System.out.println(prefix +
                "Logged Notification → " +
                "Channel: " + model.getChannel() +
                ", Recipient: " + model.getRecipient() +
                ", Message: " + model.getMsg());
    }
}