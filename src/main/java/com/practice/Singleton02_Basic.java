package com.practice;

public class Singleton02_Basic {
    private static Singleton02_Basic INSTANCE = new Singleton02_Basic();

    private Singleton02_Basic(){
        System.out.println("Constructor called.");
    }

    public static Singleton02_Basic getInstance(){
        return INSTANCE;
    }

    public void printMessage(){
        System.out.println("Instance method called.");
    }
}
