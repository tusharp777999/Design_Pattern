package com.practice;

public class SIngleton03_ThreadingTest {
    static void main() {
        Runnable runnable = ()->{
            Singleton03_Basic singleton03Basic = Singleton03_Basic.getInstance();
            System.out.println(Thread.currentThread().getName() + " :Instance HashCode: " + singleton03Basic.hashCode());
        };

        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);

        thread1.start();
        thread2.start();
    }
}
