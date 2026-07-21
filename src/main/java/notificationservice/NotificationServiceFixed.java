package notificationservice;

public class NotificationServiceFixed {
    private final Notification notification;

    public NotificationServiceFixed(Notification notification) {
        this.notification = notification;
    }

    public void send() {
        notification.send();
    }

    public static void main(String[] args) {
        NotificationServiceFixed sms = new NotificationServiceFixed(new SMSNotification());
        sms.send();

        NotificationServiceFixed email = new NotificationServiceFixed(new EmailNotification());
        email.send();
    }
}
