package com.dinesh.backend.day03;

public class UserService {

        UserRepository repository = new UserRepository();
    public void getProfile(){
        System.out.println("Service Layer: business logic checking....");
        repository.getProfile();
    }
}
