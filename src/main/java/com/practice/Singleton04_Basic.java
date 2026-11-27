package com.practice;

public class Singleton04_Basic extends Singleton04_Utility{
    private static Singleton04_Basic INSTANCE;

    private Singleton04_Basic(){
        System.out.println("Constructor executed.");
    }

    public static Singleton04_Basic getInstance(){
        if(INSTANCE == null){
            synchronized (Singleton04_Basic.class){
                if(INSTANCE == null){
                    INSTANCE = new Singleton04_Basic();
                }
            }
        }
        return INSTANCE;
    }

/*    @Override
    public Object clone() throws CloneNotSupportedException {
        return INSTANCE;
    }*/

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning not supported.");
    }
}
