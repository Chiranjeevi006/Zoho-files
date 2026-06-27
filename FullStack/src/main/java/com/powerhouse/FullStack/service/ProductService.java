package com.powerhouse.FullStack.service;

import com.powerhouse.FullStack.model.Product;
import com.powerhouse.FullStack.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    ProductRepo repo;

    ProductService(ProductRepo repo){
        this.repo=repo;
    }

    public List<Product> getProducts(){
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

    public void deleteProduct(int id){
        repo.deleteById(id);
    }
}
