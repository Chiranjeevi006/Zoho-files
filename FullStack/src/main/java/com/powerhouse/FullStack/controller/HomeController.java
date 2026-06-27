package com.powerhouse.FullStack.controller;

import com.powerhouse.FullStack.model.Product;
import com.powerhouse.FullStack.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class HomeController {
    ProductService proser;
    HomeController(ProductService proser){
        this.proser=proser;
    }

    @RequestMapping("/")
    public String greet(){
        return "Hello World...!";
    }

//    @GetMapping("/Products")
//    public List<Product> getProducts(){
//        return proser.getProducts();
//    }

    //We return here with status code
    @GetMapping("/Products")
    public ResponseEntity<List<Product>> getProducts(){
        return new ResponseEntity(proser.getProducts(), HttpStatus.OK);
    }

    @PostMapping("/Products")
    public void addProduct(@RequestBody Product p){
        proser.addProduct(p);
    }

    @PutMapping("/Products")
    public void updateProduct(@RequestBody Product p){
        proser.updateProduct(p);
    }

    @DeleteMapping("/Products/{id}")
    public void deleteProduct(@PathVariable int id){
        proser.deleteProduct(id);
    }

//    @GetMapping("/Products/{prodId}")
//    public Product getProductById(@PathVariable int prodId){
//        return proser.getProductById(prodId);
//    }

    //We return here with status code
    @GetMapping("/Products/{prodId}")
    public ResponseEntity<Product> getProductById(@PathVariable int prodId){
        Product p=proser.getProductById(prodId);
        if(p!=null){
            return new ResponseEntity<>(p,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
