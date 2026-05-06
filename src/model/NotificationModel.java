package model;

public class NotificationModel{
    String msg;
    String recipient;
    Channel channel;
    Priority priority;

    public NotificationModel(String msg, String recipient, Channel channel, Priority priority){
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