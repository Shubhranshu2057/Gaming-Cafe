package com.gamingcafe.gamingcafe.services;


import com.gamingcafe.gamingcafe.Repos.AccountRepo;
import com.gamingcafe.gamingcafe.entites.AccountEntites;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public  class loginServices {

    @Autowired
    private AccountRepo accountrepo;

    public int login(String username,String password){

        Optional<AccountEntites> userdb = accountrepo.findByusername(username);

        if(userdb.isPresent()){
            if(userdb.get().getPassword().equals(password)&&userdb.get().getFaieldattemptes()<3){
                    return  1; // Succes login
            }else if(userdb.get().getFaieldattemptes()>3){
                return 2;  // blocked account
            }
            else {
                userdb.get().setFaieldattemptes(userdb.get().getFaieldattemptes()+1);
                accountrepo.save(userdb.get());
                return 0;//Password incoorect!
            }
        }else {
            return -1;  //User not found
        }
    }
}
