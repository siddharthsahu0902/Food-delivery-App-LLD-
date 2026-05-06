package deliveryapp.facade;

import deliveryapp.Services.CartService;
import deliveryapp.Services.OrderService;
import deliveryapp.Services.RestaurantService;
import deliveryapp.enums.PaymentMethod;
import deliveryapp.models.Cart;
import deliveryapp.models.MenuItem;
import deliveryapp.models.User;

public class FoodDeliveryFacade {
    private RestaurantService restaurantService;
    private CartService cartService;
    private OrderService orderService;

    public FoodDeliveryFacade(User user) {
        this.restaurantService = RestaurantService.getInstance();
        this.cartService = new CartService(new Cart());
        this.orderService = new OrderService(user, cartService.getCart());
    }

    public void searchFood(String food) {
        restaurantService.searchMenuItem(food);
    }

    public void addToCart(MenuItem food, int quantity) {
        cartService.addToCart(food, quantity);
    }

    public void removeFromCart(MenuItem item, int quantity) {
        cartService.removeFromCart(item, quantity);
    }

    public void placeOrder(PaymentMethod method) {
        orderService.processOrder(method);
    }

}
