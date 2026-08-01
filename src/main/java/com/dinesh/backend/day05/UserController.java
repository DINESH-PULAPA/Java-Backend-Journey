package com.dinesh.backend.day05;

public class UserController {
    UserService service = new UserService();
    public  String getProfile(String UserName, String UserPassword){

        return service.getProfile(UserName,UserPassword);
    }
}
