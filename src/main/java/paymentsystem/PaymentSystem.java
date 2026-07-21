package paymentsystem;
//Open-closed principles
public class PaymentSystem {

    public void pay(String type, double amount) {
        if (type.equalsIgnoreCase("esewa")) {
            System.out.println("Paid using Esewa: " + amount);
        } else if (type.equalsIgnoreCase("khalti")) {
            System.out.println("Paid using Khalti: " + amount);
        } else if (type.equalsIgnoreCase("card")) {
            System.out.println("Paid using Card: " + amount);
        }
    }

    public static void main(String[] args) {
        PaymentSystem paymentSystem = new PaymentSystem();
        paymentSystem.pay("esewa", 1000);
        paymentSystem.pay("khalti", 2000);
    }
}
