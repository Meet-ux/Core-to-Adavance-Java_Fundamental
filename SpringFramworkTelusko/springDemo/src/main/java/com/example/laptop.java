package com.example;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class laptop implements computer {
    public laptop(){
        System.out.println("Laptop Constructor");
    }
    public void compile(){
        System.out.println("I am a compiler of laptop");
    };

}
