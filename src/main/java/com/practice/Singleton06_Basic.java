package com.practice;

public class Singleton06_Basic {
    private static Singleton06_Basic INSTANCE;
    private static boolean instantiated = false;

    private Singleton06_Basic(){
        if(instantiated){
            throw new IllegalArgumentException("Already instantiated.");
        } else {
            instantiated = true;
        }
        System.out.println("Consturctor called.");
    }

    public static Singleton06_Basic getInstance(){
        if(INSTANCE == null){
            synchronized (Singleton06_Basic.class){
                if(INSTANCE == null){
                    INSTANCE = new Singleton06_Basic();
                }
            }
        }
        return INSTANCE;
    }
}
