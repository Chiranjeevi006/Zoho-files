package com.firstapp.Application;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Desktop implements Computer {
    public void type(){
        System.out.println("Its Desktop");
    }
}
