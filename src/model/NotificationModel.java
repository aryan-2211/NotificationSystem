package model;
import java.util.PriorityQueue;

public enum Priority{
    LOW(1),
    MEDIUM(2),
    HIGH(3);
}

public enum Channel{
    WHATSAPP(1),
    EMAIL(2),
    GENERAL(3);    
}

public PriorityQueue<NotificationModel> notificationQueue = new PriorityQueue((a,b) -> b.getPriority() - a.getPriority());

public class NotificationModel{
    String msg;
    String recipient;
    Channel channel;
    Priority priority;

    public NotificationModel(String msg, String recipient, Channel channel, Piority priority){
        this.msg = msg;
        this.recipient = recipient;
        this.channel = channel;
        this.priority = priority;
    }

    public String getMsg(){ return msg;}
    public String getRecipient() { return recipient; }
    public Channel getChannel(){ return channel; }
    public Priority getPriority(){ return priority; }
}