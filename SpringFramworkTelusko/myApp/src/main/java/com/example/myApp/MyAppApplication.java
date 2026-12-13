package com.example.myApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyAppApplication {

	public static void main(String[] args) {

//        SpringApplication.run(MyAppApplication.class, args);

        ApplicationContext context = SpringApplication.run(MyAppApplication.class, args);
        Dev dev = context.getBean(Dev.class);
        dev.intro();

    }

}
