package com.example.item_management.item_index;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ItemIndex {
    @GetMapping("/index")
    public String index(){
        return "index";
    }
}
