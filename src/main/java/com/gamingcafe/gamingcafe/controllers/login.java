package com.gamingcafe.gamingcafe.controllers;
import com.gamingcafe.gamingcafe.services.loginServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class login {
    @Autowired
    private loginServices Loginserve;
    @GetMapping("/login")
    public String showPage(){
            return ("login");
        }
    @PostMapping("/login")
    public String Loginvalid(@RequestParam String username, @RequestParam String password, Model model){
       int acces = Loginserve.login(username,password);
        if(acces==1){
            model.addAttribute("message","Succefully Logined!");
            return "redirect:home";
        }else if (acces==-1){
            model.addAttribute("message","Username not Found!");

        } else if (acces==2){
            model.addAttribute("message","Account Blocked");
            return "redirect:blocked";
        } else {
            model.addAttribute("message","Password Incorect!");

        }
        return "login";
    }

}
