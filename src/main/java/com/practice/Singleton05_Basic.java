package com.practice;

import java.io.InputStream;

public class Singleton05_Basic extends Singleton05_Utility{
    private static Singleton05_Basic INSTANCE;

    private Singleton05_Basic(){
        System.out.println("Constructor called.");
    }

    public static Singleton05_Basic getInstance(){
        if (INSTANCE == null){
            synchronized (Singleton05_Basic.class){
                if (INSTANCE == null){
                    INSTANCE = new Singleton05_Basic();
                }
            }
        }
        return INSTANCE;
    }

/*    private Object readResolve(){
        return INSTANCE;
    }*/

    private Object readResolve(){
        throw new IllegalArgumentException("Serialization not supported.");
    }
}
