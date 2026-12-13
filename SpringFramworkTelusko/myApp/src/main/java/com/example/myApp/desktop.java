package com.example.myApp;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary

public class desktop implements computer{
    public void compile(){
        System.out.println("I am a compile of computerr");
    };
}
