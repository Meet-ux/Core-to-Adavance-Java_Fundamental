package com.example;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class desktop  implements computer {
    public desktop(){
        System.out.println("Desktop Constructor");
    }
    public void compile(){
        System.out.println("I am a compiler OF desktop");
    };

}
