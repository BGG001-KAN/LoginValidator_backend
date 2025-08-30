package com.example.LoginValidator;

public class LoginRequest {

     private String username= "Bharath";
     private String password = "Something";

    public LoginRequest() {
    }

    public LoginRequest(String username, String password) {
        this.password=password;
        this.username=username;
    }

    public String getusername() {
        return username;
    }

    public void setusername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setpassword(String password) {
        this.password = password;
    }
}
