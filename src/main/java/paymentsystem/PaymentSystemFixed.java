package paymentsystem;

public class PaymentSystemFixed {
    private final Payment payment;

    public PaymentSystemFixed(Payment payment) {
        this.payment = payment;
    }

    public void pay(double amount) {
        payment.pay(amount);
    }

    public static void main(String[] args) {
        PaymentSystemFixed esewa = new PaymentSystemFixed(new EsewaPayment());
        esewa.pay(1000);

        PaymentSystemFixed khalti = new PaymentSystemFixed(new KhaltiPayment());
        khalti.pay(2000);

        PaymentSystemFixed card = new PaymentSystemFixed(new CardPayment());
        card.pay(3000);
    }
}
