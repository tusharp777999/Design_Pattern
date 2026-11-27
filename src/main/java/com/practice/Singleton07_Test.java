package com.practice;

public class Singleton07_Test {
    static void main() {
        Singleton07_Basic singleton07Basic = Singleton07_Basic.INSTANCE;

        System.out.println("singleton07Basic: " + singleton07Basic.hashCode());
    }
}
