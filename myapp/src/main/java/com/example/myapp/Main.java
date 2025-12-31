 package com.example.myapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class Main {
    @GetMapping("/")
    public String m() {
        return "hello";
    }

}
