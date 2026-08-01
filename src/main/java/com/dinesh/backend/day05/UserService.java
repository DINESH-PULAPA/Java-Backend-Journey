package com.dinesh.backend.day05;


public class UserService {
    UserRepository repository = new UserRepository();
    public String getProfile(String UserName,String UserPassword){

        return repository.getProfile(UserName,UserPassword);
    }
}
