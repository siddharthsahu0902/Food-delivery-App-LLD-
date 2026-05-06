package deliveryapp.strategy;

public class UPIpaymentStrategy implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Payment completed thorugh UPI.");
    }
}
