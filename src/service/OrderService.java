package service;

import entity.Customer;
import entity.Order;
import entity.Product;
import repository.CustomerRepository;
import repository.OrderRepository;
import repository.ProductRepository;

public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository1, CustomerRepository customerRepository, ProductRepository productRepository){
        this.orderRepository = orderRepository1;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public void createOrder(int customerId, int productId, int quantity){

        Customer customer=customerRepository.getById(customerId);
        if(customer==null){
            System.out.println("Müşteri bulunamadı");
            return;
        }
        Product product=productRepository.getById(productId);
        if(product==null){
          System.out.println("Ürün bulunamadı");
          return;
        }

        if (product.getStock()<quantity){
            System.out.println("Yetersiz stok");
            return;
        }
        product.setStock(product.getStock()-quantity);

       Order order=new Order(customer.getId());
       order.addItem(product,quantity);

        orderRepository.add(order);

        System.out.println("Sipariş oluşturuldu. Toplam tutar: "+ order.getTotalPrice());




    }
}
