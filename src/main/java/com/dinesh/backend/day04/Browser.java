package com.dinesh.backend.day04;

public class Browser {
    public static void main(String[] args) {
        UserController controller = new UserController();
         String name = controller.returnName();
         System.out.println(name);
    }
}
