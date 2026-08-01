package com.dinesh.backend.day04;

public class UserService {
    UserRepository repository = new UserRepository();
          public String returnName(){
            String s = repository.returnName();
            return s;
          }
}
