package deliveryapp.factory;

import deliveryapp.enums.PaymentMethod;
import deliveryapp.strategy.CODPaymentStrategy;
import deliveryapp.strategy.CardPaymentStrategy;
import deliveryapp.strategy.PaymentStrategy;
import deliveryapp.strategy.UPIpaymentStrategy;

public class PaymentFactory {
    public static PaymentStrategy getPaymentStrategy(PaymentMethod method, double amount) {
        switch (method) {
            case COD:
                return new CODPaymentStrategy();
            case UPI:
                return new UPIpaymentStrategy();

            case CARD:
                return new CardPaymentStrategy();

            default:
                throw new IllegalArgumentException("Provided method does not exists.");
        }
    }
}
