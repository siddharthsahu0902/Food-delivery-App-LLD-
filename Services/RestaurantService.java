package deliveryapp.Services;

import java.util.ArrayList;
import java.util.List;

import deliveryapp.models.MenuItem;
import deliveryapp.models.Restaurant;
import deliveryapp.models.Review;

public class RestaurantService {
    private static final RestaurantService INSTANCE = new RestaurantService();

    private List<Restaurant> restaurantList;

    private RestaurantService() {
        this.restaurantList = new ArrayList<>();
    }

    public static RestaurantService getInstance() {
        return INSTANCE;
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurantList.add(restaurant);
    }

    public void removeRestaurant(Restaurant restaurant) {
        for (int i = 0; i < restaurantList.size(); i++) {
            if (restaurantList.get(i).getId() == restaurant.getId()) {
                restaurantList.remove(i);
            }
        }
    }

    public void addMenuItem(Restaurant restaurant, MenuItem item) {
        for (Restaurant r : restaurantList) {
            if (r.getId() == restaurant.getId()) {
                r.addMenuItem(item);
                // System.out.println("Added " + item.getItemName() + " at " + r.getName());
            }
        }
    }

    public void removeMenuItem(Restaurant restaurant, MenuItem item) {
        for (Restaurant r : restaurantList) {
            if (r.getId() == restaurant.getId()) {
                r.removeMenuItem(item);
            }
        }
    }

    public void giveReview(Restaurant restaurant, Review review) {
        restaurant.addReview(review);
    }

    public void searchMenuItem(String item) {
        boolean found = false;
        for (Restaurant restaurant : restaurantList) {
            if (restaurant.checkIfExists(item)) {
                found = true;
                MenuItem menuItem = restaurant.getItemByName(item);
                System.out.println(
                        "Menu Item :" + menuItem.getItemName() + " at : " + menuItem.getPrice() + " from "
                                + restaurant.getName());
            }
        }
        if (!found) {
            System.out.println(item + ": Item not found.");
        }
        return;
    }

}
