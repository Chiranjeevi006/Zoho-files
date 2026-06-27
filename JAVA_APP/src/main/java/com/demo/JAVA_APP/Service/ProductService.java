package com.demo.JAVA_APP.Service;

import com.demo.JAVA_APP.Model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service

public class ProductService {
    List<Product> productList= new ArrayList<>(Arrays.asList(
            new Product(1,"Laptop",50000),
            new Product(2,"Mobile",20000),
            new Product(3,"Tablet",30000)
    ));

    public List<Product> getProductList(){
        return productList;
    }

    public Product getProductById(int prodId){
        for(Product p:productList){
            if(p.getProducId()==prodId){
                return p;
            }
        }
        return null;
    }

    public void addProduct(Product p){
        productList.add(p);
    }

    public void updateProduct(Product p){
        int i=0;
        for(Product pr:productList){
            if(p.getProducId()==pr.getProducId()){
                break;
            }
            i++;
        }
        productList.set(i,p);
    }

    public void deleteProduct(int id) {
        int i=0;
        for(Product pr:productList){
            if(pr.getProducId()==id){
                break;
            }
            i++;
        }
        productList.remove(i);
    }
}
