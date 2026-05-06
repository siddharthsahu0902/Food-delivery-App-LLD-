package deliveryapp.Services;

import deliveryapp.models.Cart;
import deliveryapp.models.MenuItem;

public class CartService {
    private Cart cart;

    public CartService(Cart cart) {
        this.cart = cart;
    }

    public void addToCart(MenuItem item, int quantity) {
        cart.addToCart(item, quantity);
    }

    public void removeFromCart(MenuItem item, int quantity) {
        cart.removeFromCart(item, quantity);
    }

    public Cart getCart() {
        return cart;
    }
}
