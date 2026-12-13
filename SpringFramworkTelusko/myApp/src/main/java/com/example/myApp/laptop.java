package com.example.myApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class laptop implements computer {

    public void compile(){
        System.out.println("I am a compiler");
    };

}
