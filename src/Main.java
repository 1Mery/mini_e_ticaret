import entity.Customer;
import entity.Order;
import entity.OrderItem;
import entity.Product;
import repository.CustomerRepository;
import repository.OrderRepository;
import repository.ProductRepository;
import service.CustomerService;
import service.OrderService;
import service.ProductService;

public class Main {
    public static void main(String[] args) {

        CustomerRepository customerRepository=new CustomerRepository();
        CustomerService customerService=new CustomerService(customerRepository);

        ProductRepository productRepository= new ProductRepository();
        ProductService productService = new ProductService(productRepository);

        OrderRepository orderRepository= new OrderRepository();
        OrderService orderService= new OrderService(orderRepository,customerRepository,productRepository);


        Customer c1= new Customer(1,"Meryem","merye@gmail.com",555);
        customerService.add(c1);

        System.out.println("Müşteri listesi");
        for (Customer customer: customerService.getAll()){
            System.out.println("Müşteri ismi:"+customer.getCustomer_name()+"\n");
        }


        Product p1= new Product(1,"Bilgisayar",10,5);
        System.out.println("Ürün:"+ p1.getProduct_name()+" "+"fiyat:"+p1.getPrice()+"\n");
        productService.add(p1);

        orderService.createOrder(1,1,2);

        for (Order order : orderRepository.getAll()) {
            System.out.println("Müşteri isim: " + c1.getCustomer_name());
            System.out.println("Toplam Tutar: " + order.getTotalPrice());

            for (OrderItem item : order.getItems()) {
                System.out.println("  Ürün ID: " + item.getProductId() +
                        ", Adet: " + item.getQuantity() +
                        ", Tutar: " + item.getTotalPrice());
            }

        }
    }
}