package repository;

import entity.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository implements IRepository<Order>{
    private List<Order> orders= new ArrayList<>();

    public void add(Order order) {
        orders.add(order);
    }

    public List<Order> getAll() {
        return orders;
    }

    public Order getById(int id) {
        for (Order o : orders) {
            if (o.getId() == id) {
                return o;
            }
        }
        return null;
    }


}
