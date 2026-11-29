package com.gamingcafe.gamingcafe.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class blockedControler {

    @GetMapping("/blocked")
    public String showpage(){
        return "blocked";
    }
}
