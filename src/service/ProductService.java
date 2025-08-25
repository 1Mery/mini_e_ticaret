package service;

import entity.Product;
import repository.ProductRepository;

public class ProductService {
    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void add(Product product){
        if(product.getPrice()<0){
            System.out.println("Ürün fiyatı sıfırdan küçük olamaz");
        }

        productRepository.add(product);
    }




}
