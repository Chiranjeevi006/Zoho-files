package com.firstapp.Application;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer{
    public void type(){
        System.out.println("Its Laptop");
    }
}
