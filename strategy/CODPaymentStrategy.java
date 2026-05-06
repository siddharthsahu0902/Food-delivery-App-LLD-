package deliveryapp.strategy;

public class CODPaymentStrategy implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Payment completed thorugh Cash on delivery..");
    }
}
