package com.demo.JAVA_APP.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    private int producId;
    private String productName;
    private int price;
}
