package com.practice;

public class Singleton03_Basic {
    private Singleton03_Basic(){
        System.out.println("Constructor called.");
    }

    private static class Singleton03_Basic_InnerClass{
        private static Singleton03_Basic singleton03Basic = new Singleton03_Basic();
    }

    public static Singleton03_Basic getInstance(){
        return Singleton03_Basic_InnerClass.singleton03Basic;
    }

    private void printMessage(){
        System.out.println("Instance method called.");
    }
}
