package deliveryapp.models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final int id;
    private final String name;
    private String email;
    private String phone;
    private Address address;
    private List<Order> orders;

    public User(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        this.orders.add(order);
    }

    public Address getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void getOrderHistory() {
        for (Order order : orders) {
            order.getOrderDetails();
            System.out.println("________________");
        }
    }

}
