package com.gamingcafe.gamingcafe.services;

import com.gamingcafe.gamingcafe.Repos.AccountRepo;
import com.gamingcafe.gamingcafe.entites.AccountEntites;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class newaccountServices {

    @Autowired
    private AccountRepo accrepo;

    public int registervalidotor(String username,String email,String password){

        Optional<AccountEntites> userdb = accrepo.findByusername(username);
        if(userdb.isPresent()){
            return  -1; // User Already exists!
        }else{
            AccountEntites newuser = new AccountEntites();
            newuser.setUsername(username);
            newuser.setEmail(email);
            newuser.setPassword(password);
            newuser.setFaieldattemptes(0);
            newuser.setRole("User");
            accrepo.save(newuser);
            return 1; // susscesfully created
        }
    }
}
