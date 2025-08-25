package entity;


import java.util.ArrayList;
import java.util.List;

public class Order {


   private int id;
   private double totalPrice;
   private  int customerId;
   List<OrderItem> items ;

   public Order(int customerId) {
      this.customerId = customerId;
      this.items = new ArrayList<>();
      this.totalPrice = 0.0;
   }

   public void addItem(Product product, int quantity) {
      double itemTotal = product.getPrice() * quantity;
      OrderItem item = new OrderItem(product.getId(), quantity, itemTotal);
      this.items.add(item);
      this.totalPrice += itemTotal;
   }


   public int getId() { return id; }
   public void setId(int id) { this.id = id; }

   public double getTotalPrice() { return totalPrice; }

   public int getCustomerId() { return customerId; }

   public List<OrderItem> getItems() { return items; }


}
