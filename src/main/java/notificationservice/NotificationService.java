package notificationservice;

public class NotificationService {

    public void send(String type) {
        if (type.equals("SMS")) {
            System.out.println("SMS Sent");
        } else if (type.equals("EMAIL")) {
            System.out.println("Email Sent");
        }
    }

    public static void main(String[] args) {
        NotificationService ns = new NotificationService();
        ns.send("SMS");
        ns.send("EMAIL");
    }
}
