package repository;


import entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements  IRepository<Product>{

    private final List<Product> products= new ArrayList<>();

    public void add(Product product) {
        products.add(product);
    }

    public List<Product> getAll() {
        return products;
    }

    public Product getById(int id) {
        for(Product product : products){
            if(product.getId()==id){
                return product;
            }
        }
        return null;
    }

}
