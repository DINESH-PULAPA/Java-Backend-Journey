package com.dinesh.backend.day05;

public class Browser {
    public static void main(String[] args) {
        UserController controller = new UserController();

       String s = controller.getProfile("Dinesh","1234");
       System.out.println(s);
    }
}
