package com.practice;

public class Singleton01_Test {
    static void main() {
        Singleton01_Basic singleton01_Basic = Singleton01_Basic.getINSTANCE();
        singleton01_Basic.printMessage();
    }
}
