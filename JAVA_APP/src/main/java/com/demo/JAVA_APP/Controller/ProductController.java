package com.demo.JAVA_APP.Controller;

import com.demo.JAVA_APP.Model.Product;
import com.demo.JAVA_APP.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping("/Products")
    public List<Product> getProduct(){
        return productService.getProductList();
    }

    @RequestMapping("/Products/{prodId}")
    public Product getProductById(@PathVariable int prodId){
        return productService.getProductById(prodId);
    }

    @PostMapping("/Products")
    public void addProduct(@RequestBody Product p){
         productService.addProduct(p);
    }

    @PutMapping("/Products")
    public void updateProduct(@RequestBody Product p){
        productService.updateProduct(p);
    }

    @DeleteMapping("/Products/{proId}")
    public void deleteProduct(@PathVariable int proId){
        productService.deleteProduct(proId);
    }
}
