package com.dinesh.backend.day04;

public class UserController {
    UserService service = new UserService();
    public String returnName(){
      String s = service.returnName();
      return s;
    }
}
