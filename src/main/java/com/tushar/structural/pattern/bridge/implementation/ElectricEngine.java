package com.tushar.structural.pattern.bridge.implementation;

public class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("ElectricEngine:start()");
    }
}
