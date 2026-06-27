package com.firstapp.Application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {
//    @Autowired
//    @Qualifier("laptop")
    Computer comp;

    Dev(@Qualifier("laptop") Computer comp){
        this.comp=comp;
    }
    public void build(){
        comp.type();
        System.out.println("Working on it.......!");
    }
}
