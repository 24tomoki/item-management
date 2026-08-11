package com.example.item_management;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class HelloController {
    
    @GetMapping("/Hello")
    public String Hello(){
        return "Hello Controller";
    }

}
