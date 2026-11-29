package com.gamingcafe.gamingcafe.controllers;


import com.gamingcafe.gamingcafe.services.newaccountServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class newaccount {

    @Autowired
    public newaccountServices newaccserv;

    @GetMapping ("/signup")
    public String showpage(){
        return "signup";
    }

    @PostMapping("/signup")
    public String register(@RequestParam String username, @RequestParam String email, @RequestParam String password, Model model){

         int result = newaccserv.registervalidotor(username,email,password);

         if(result==1){
             model.addAttribute("message","Succesfully Created Acount");
             return "login";
         }else {
             model.addAttribute("message","Username is already exist !");
             return "signup";
         }

    }


}
