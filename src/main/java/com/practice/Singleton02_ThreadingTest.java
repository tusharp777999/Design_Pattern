package com.practice;

public class Singleton02_ThreadingTest {
    static void main() {
        Runnable runnable = ()->{
            Singleton02_Basic singleton02Basic = Singleton02_Basic.getInstance();
            System.out.println(Thread.currentThread().getName() + " :Instance HashCode: " + singleton02Basic.hashCode());
        };

        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);

        thread1.start();
        thread2.start();
    }
}