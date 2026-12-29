package day3;
import java.util.List;
import java.util.ArrayList;

public class Main {
    static void main() {
        // Compile-Time Polymorphism (Method Overloading)
        // Runtime Polymorphism (Method Overriding)
        // Dynamic Method Dispatch ( Parent obj = new Child(); )

        // Parent reference list holding different child objects
        List<Notification> alerts = new ArrayList<>();
        alerts.add(new EmailNotification("riju@mockapi.dev"));
        alerts.add(new SMSNotification("+97-6969696969"));
        alerts.add(new SlackNotification("#api-gateway-alerts"));

        System.out.println("=== Dispatching Routine Health Checks ===");
        for(Notification alert:alerts){
            alert.send("Service Health Check passed (200 OK)");

            //down casting to access child specific feature
            if(alert instanceof EmailNotification){
                EmailNotification emailAlert = (EmailNotification) alert;
                emailAlert.attachPdf("latency.pdf");
            }
        }
        System.out.println("=== Dispatching Critical Incident ===");
        Notification criticalAlert = new SlackNotification("#prod_incident");
        // calls overloaded method in parent class
        criticalAlert.send("PostgreSQL connection pool exhausted (500 Error)",true);
    }
}
