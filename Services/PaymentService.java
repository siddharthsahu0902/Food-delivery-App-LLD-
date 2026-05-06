package deliveryapp.Services;

import deliveryapp.enums.PaymentMethod;
import deliveryapp.factory.PaymentFactory;
import deliveryapp.strategy.PaymentStrategy;

public class PaymentService {
    private PaymentMethod method;
    private double amount;

    public PaymentService(PaymentMethod method, double amount) {
        this.method = method;
        this.amount = amount;
    }

    public boolean processPayment() {
        PaymentStrategy paymentStrategy = PaymentFactory.getPaymentStrategy(method, amount);
        paymentStrategy.pay(amount);
        return true;
    }
}
