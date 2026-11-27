package com.practice;

public class Singleton04_Test {
    static void main() throws CloneNotSupportedException {
        Singleton04_Basic singleton04Basic = Singleton04_Basic.getInstance();
        Singleton04_Basic singleton04Basic1 = (Singleton04_Basic) singleton04Basic.clone();
        System.out.println("singleton04Basic: " + singleton04Basic.hashCode());
        System.out.println("singleton04Basic1: " + singleton04Basic1.hashCode());
    }
}
