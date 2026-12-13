package com.example.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    @Autowired //Field injection
    @Qualifier("laptop")
    private  computer comp ;

//    public Dev(laptop laptop) {
//        this.laptop = laptop;
//    }

    @Autowired
    public void setLaptop(laptop laptop) {
        this.comp = laptop;
    }

    public void intro(){
        comp.compile();
        System.out.print("Hello I am developer");
    };
}
