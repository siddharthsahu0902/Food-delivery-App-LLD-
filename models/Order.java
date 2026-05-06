package deliveryapp.models;

import deliveryapp.enums.OrderStatus;

public class Order {
    private final int id;
    private final User user;
    private Cart cart;
    private double amount;
    private OrderStatus status;

    public Order(int id, User user, Cart cart) {
        this.id = id;
        this.user = user;
        this.cart = cart;
        this.status = OrderStatus.PREPARING;
    }

    public void getOrderDetails() {
        System.out.println("OrderStatus : " + status);
        cart.printCart();
    }
}
