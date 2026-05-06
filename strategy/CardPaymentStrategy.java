package deliveryapp.strategy;

public class CardPaymentStrategy implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Payment completed thorugh Card payment.");
    }
}
