package com.dinesh.backend.day05;

public class UserRepository {
    public String getProfile(String UserName, String UserPassword){

        if(UserName.equals("Dinesh") &&
           UserPassword.equals("1234")){
            return "Login Sucessfull";
        }
        return "Invalid Credientials";
    }
}
