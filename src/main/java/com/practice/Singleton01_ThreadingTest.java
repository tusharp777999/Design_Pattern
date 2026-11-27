package com.practice;

public class Singleton01_ThreadingTest {
    static void main() {
        Runnable runnable = () -> {
            Singleton01_Basic singleton01Basic = Singleton01_Basic.getINSTANCE();
            System.out.println(Thread.currentThread().getName()+" : Instance HashCode : " + singleton01Basic.hashCode());
        };

        Thread thread01 = new Thread(runnable);
        Thread thread02 = new Thread(runnable);

        thread01.start();
        thread02.start();
    }
}
