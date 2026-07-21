package notificationservice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class NotificationServiceFixedTest {

    @Test
    void testSendSMS() {
        NotificationServiceFixed ns = new NotificationServiceFixed(new SMSNotification());
        assertDoesNotThrow(ns::send);
    }

    @Test
    void testSendEmail() {
        NotificationServiceFixed ns = new NotificationServiceFixed(new EmailNotification());
        assertDoesNotThrow(ns::send);
    }
}
