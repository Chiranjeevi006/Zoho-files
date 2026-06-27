package com.SpringBoot.ApplicationDemo.Service;

import com.SpringBoot.ApplicationDemo.Model.Product;
import com.SpringBoot.ApplicationDemo.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service

public class ProductService {
    @Autowired
    ProductRepo repo;

//    List<Product> productList= new ArrayList<>(Arrays.asList(
//            new Product(1,"Laptop",50000),
//            new Product(2,"Mobile",20000),
//            new Product(3,"Tablet",30000)
//    ));

    public List<Product> getProductList(){
        return repo.findAll();
    }

    public Product getProductById(int prodId){
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product p){
        repo.save(p);
    }

    public void updateProduct(Product p){
        repo.save(p);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
}
