package com.dinesh.backend.day03;

public class UserController {
    UserService service = new UserService();
     public void getProfile(){
         System.out.println("Controller: controller is processing");

         service.getProfile();
        }
    }
