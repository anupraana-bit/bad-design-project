package paymentsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PaymentSystemFixedTest {

    @Test
    void testPayWithEsewa() {
        PaymentSystemFixed ps = new PaymentSystemFixed(new EsewaPayment());
        assertDoesNotThrow(() -> ps.pay(1000));
    }

    @Test
    void testPayWithKhalti() {
        PaymentSystemFixed ps = new PaymentSystemFixed(new KhaltiPayment());
        assertDoesNotThrow(() -> ps.pay(2000));
    }

    @Test
    void testPayWithCard() {
        PaymentSystemFixed ps = new PaymentSystemFixed(new CardPayment());
        assertDoesNotThrow(() -> ps.pay(3000));
    }
}
