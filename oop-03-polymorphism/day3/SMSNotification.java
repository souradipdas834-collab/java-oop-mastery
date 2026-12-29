package day3;

public class SMSNotification extends Notification{
    public SMSNotification(String recipient) {
        super(recipient);
    }
    @Override
    public void send(String message){
        System.out.println("[SMS] Phone: " + recipient + " | Text: " + message);
    }
}
