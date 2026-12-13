package com.example.SimpleWebApp.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    //@ResponseBody
    public String greet(){
        return "Hello World! Welcome to MeetCode";
    }

    @RequestMapping("/about")
    public String about(){
        return "We Provide Solutions to problems";
    }
}
