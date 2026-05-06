package deliveryapp.models;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private final int id;
    private final String name;
    private String address;
    private List<MenuItem> menu;
    private List<Review> reviews;

    public Restaurant(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.menu = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    public String getAddress() {
        return address;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean checkIfExists(String item) {
        for (MenuItem it : menu) {
            if (it.getItemName().equals(item)) {
                return true;
            }
        }
        return false;
    }

    public MenuItem getItemByName(String name) {
        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).getItemName().equals(name)) {
                return menu.get(i);
            }
        }
        return null;
    }

    public void addMenuItem(MenuItem item) {
        if (checkIfExists(item.getItemName())) {
            System.out.println("Item already exists in the menu.");
            return;
        }
        this.menu.add(item);
        return;
    }

    public void removeMenuItem(MenuItem item) {
        if (!checkIfExists(item.getItemName())) {
            System.out.println("Item Does not exists in the menu.");
            return;
        }
        this.menu.remove(item);
    }

    public void addReview(Review review) {
        this.reviews.add(review);
    }

}
