package logger;
import model.*;

public NotificationLogger implements Logger{
    NotificationModel data;

    public NotificationLogger(NotificationModel data){
        this.data = data;
    }

    public void log(){
        while(!pq.isEmpty()){
            NotificationModel data = pq.poll();
            logHelper(data);
        }
    }

    private void logHelper(NotificationModel data){
        System.out.println("PRIORITY : " + data.priority + "." + 
                           " Received Message : " + data.msg + 
                           " through " + channel + 
                           " Signed by " + recipient);
    }
}