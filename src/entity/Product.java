package entity;

public class Product {

   private int id;
   private String product_name;

   public int getId() {
      return id;
   }

   public String getProduct_name() {
      return product_name;
   }

   public double getPrice() {
      return price;
   }

   public int getStock() {
      return stock;
   }

   public Product(int id, String product_name, double price, int stock) {
      this.id = id;
      this.product_name = product_name;
      this.price = price;
      this.stock = stock;
   }

   public void setStock(int stock) {
      this.stock = stock;
   }

   private double price;
   private int stock;

}
