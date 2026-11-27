package com.practice;

public class Singleton01_Basic {
    private static Singleton01_Basic INSTANCE;

    private Singleton01_Basic(){
        System.out.println("Constructor called.");
    }

    /*public static Singleton01_Basic getINSTANCE(){
        if(INSTANCE == null){
            INSTANCE = new Singleton01_Basic();
        }
        return INSTANCE;
    }*/

    /*public synchronized static Singleton01_Basic getINSTANCE(){
        if(INSTANCE == null){
            INSTANCE = new Singleton01_Basic();
        }
        return INSTANCE;
    }*/

    /*public static Singleton01_Basic getINSTANCE(){
        synchronized (Singleton01_Basic.class) {
            if (INSTANCE == null) {
                INSTANCE = new Singleton01_Basic();
            }
        }
        return INSTANCE;
    }*/

    public static Singleton01_Basic getINSTANCE(){
        if(INSTANCE == null) {
            synchronized (Singleton01_Basic.class) {
                if (INSTANCE == null) {
                    INSTANCE = new Singleton01_Basic();
                }
            }
        }
        return INSTANCE;
    }

    public void printMessage(){
        System.out.println("Instance method called.");
    }
}