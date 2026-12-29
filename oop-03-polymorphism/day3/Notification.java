package day3;

public class Notification {
    protected String recipient;
    public Notification(String recipient){
        this.recipient = recipient;
    }
    // Base method(Overridden by subclasses)
    public void send(String message){
        System.out.println("[GENERIC] TO: " +recipient + " | Message: " + message);
    }
    //Overloaded method (Compile-time polymorphism)
    public void send(String message, boolean isUrgent){
        if(isUrgent){
            System.out.println("[URGENT ALERT] To : "+ recipient +"| Message :" +message);
        }
        else{
            send(message);
        }
    }
}
