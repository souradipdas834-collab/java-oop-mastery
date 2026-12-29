package day3;

public class EmailNotification extends Notification{
    public EmailNotification(String recipient) {
        super(recipient);
    }
    @Override
    public void send(String message){
        System.out.println("[EMAIL] To: " + recipient + " | Body: " + message);
    }
    // Child-specific method
    public void attachPdf(String fileName){
        if(fileName != null && !fileName.isEmpty()) System.out.println("Attached");
    }
}
