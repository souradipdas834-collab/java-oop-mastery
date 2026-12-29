package day3;

public class SlackNotification extends Notification{
    public SlackNotification(String recipient) {
        super(recipient);
    }
    @Override
    public void send(String message){
        System.out.println("[SLACK] Channel: " + recipient + " | Alert: " + message);
    }
}
