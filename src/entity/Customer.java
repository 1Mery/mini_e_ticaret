package entity;

public class Customer {

   private int id;


   public String getCustomer_name() {
      return customer_name;
   }

   public int getId() {
      return id;
   }

   public Customer(int id, String customer_name, String email, int phone) {
      this.id = id;
      this.customer_name = customer_name;
      this.email = email;
      this.phone = phone;
   }

   private String customer_name;
   private String email;
   private int phone;

}
