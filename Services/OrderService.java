package deliveryapp.Services;

import deliveryapp.enums.PaymentMethod;
import deliveryapp.models.Cart;
import deliveryapp.models.Order;
import deliveryapp.models.User;

public class OrderService {
    private User user;
    private Cart cart;

    private PaymentMethod method;

    public OrderService(User user, Cart cart) {
        this.user = user;
        this.cart = cart;
    }

    public Order processOrder(PaymentMethod method) {
        double payable = cart.getCartAmount();
        System.out.println("Payabale : " + payable);
        PaymentService paymentService = new PaymentService(method, payable);
        boolean paymentStatus = paymentService.processPayment();
        if (!paymentStatus) {
            throw new RuntimeException("Payment Failed");
        }
        System.out.println("Payment Successful.");

        Order order = new Order(0, user, cart);
        order.getOrderDetails();
        user.addOrder(order);
        return order;
    }
}
