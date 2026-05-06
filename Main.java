package deliveryapp;

import deliveryapp.Services.RestaurantService;
import deliveryapp.enums.PaymentMethod;
import deliveryapp.facade.FoodDeliveryFacade;
import deliveryapp.models.MenuItem;
import deliveryapp.models.Restaurant;
import deliveryapp.models.User;

public class Main {
    public static void main(String args[]) {
        Restaurant restaurant1 = new Restaurant(0, "Sid's", "Pan ki dukan ke uper");
        Restaurant restaurant2 = new Restaurant(1, "VASU DEV RAYA", "Bangle ke piche");
        Restaurant restaurant3 = new Restaurant(2, "Ram mandir", "Chunni ke niche");

        MenuItem item1 = new MenuItem(0, "Kebab", 120.0);
        MenuItem item2 = new MenuItem(2, "Biryani", 100.0);
        MenuItem item3 = new MenuItem(3, "Biryani", 107.30);
        MenuItem item4 = new MenuItem(4, "Kachori", 71.30);
        MenuItem item5 = new MenuItem(5, "Pani puri", 30);
        MenuItem item6 = new MenuItem(6, "Rabri", 10.99);

        RestaurantService restaurantService = RestaurantService.getInstance();
        restaurantService.addRestaurant(restaurant3);
        restaurantService.addRestaurant(restaurant2);
        restaurantService.addRestaurant(restaurant1);

        restaurantService.addMenuItem(restaurant1, item6);
        restaurantService.addMenuItem(restaurant2, item2);
        restaurantService.addMenuItem(restaurant1, item3);
        restaurantService.addMenuItem(restaurant3, item4);
        restaurantService.addMenuItem(restaurant3, item1);
        restaurantService.addMenuItem(restaurant2, item5);

        User newUser = new User(0, "Siddharth", "ahx@gmal.com", "090239");

        FoodDeliveryFacade app = new FoodDeliveryFacade(newUser);
        app.searchFood("Biryani");

        app.addToCart(item6, 3);
        app.addToCart(item4, 2);
        app.addToCart(item5, 4);

        app.placeOrder(PaymentMethod.UPI);
    }
}
