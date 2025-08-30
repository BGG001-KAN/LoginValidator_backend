package com.example.LoginValidator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/validator")
public class LoginValidatorController {


    public  LoginRequest loginRequest = new LoginRequest();

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest){
       if(this.loginRequest.getPassword().equals(loginRequest.getPassword()) && this.loginRequest.getusername().equals(loginRequest.getusername())){
           return "login sucessfull";
       }
       else{
           throw new IllegalStateException("please provide proper creds");
       }
 }
}
