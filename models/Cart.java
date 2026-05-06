package deliveryapp.models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<MenuItem, Integer> list;

    public Cart() {
        this.list = new HashMap<>();
    }

    public void addToCart(MenuItem item, int quantity) {
        list.put(item, list.getOrDefault(item, 0) + Integer.valueOf(quantity));
    }

    public void removeFromCart(MenuItem item, int quantity) {
        if (!list.containsKey(item)) {
            System.out.println("Item does not exists in the cart.");
            return;
        }
        int current_quantity = list.get(item);
        if (current_quantity - quantity > 0) {
            list.put(item, current_quantity - quantity);
        } else {
            list.remove(item);
        }

    }

    public void clearCart() {
        list.clear();
    }

    public void printCart() {
        if (list.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }
        for (Map.Entry<MenuItem, Integer> entry : list.entrySet()) {
            MenuItem item = entry.getKey();
            int quantity = entry.getValue();

            System.out.println(item.getItemName() + "x" + quantity);
        }
    }

    public double getCartAmount() {
        if (list.isEmpty()) {
            return 0.0;
        }
        double amount = 0.0;
        for (Map.Entry<MenuItem, Integer> entry : list.entrySet()) {
            int quantity = entry.getValue();
            double cost = entry.getKey().getPrice();
            amount += (double) (quantity * cost);
        }
        return amount;
    }
}
