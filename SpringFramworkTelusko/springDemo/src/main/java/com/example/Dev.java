package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    private computer com;

    public void setCom(computer com) {
        this.com = com ;
    }
    public computer getCom() {
        return com;
    }

    public Dev() {
        System.out.println("Dev Constructor");
    }
    public void build(){
        System.out.println("Hello I am developer");
        com.compile();
    };
}
