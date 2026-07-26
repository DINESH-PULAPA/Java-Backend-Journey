package com.dinesh.backend.day01;

import javax.swing.*;
import java.net.SocketOption;

public class MemoryDemo {
    static int a = 10;
    public static void main(String[] args){
        int a = 20;
        System.out.println(a +" local variable");
        System.out.println(MemoryDemo.a +" static variable belongs to class");
    }
}
