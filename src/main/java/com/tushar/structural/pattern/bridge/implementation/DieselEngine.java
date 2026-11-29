package com.tushar.structural.pattern.bridge.implementation;

public class DieselEngine implements Engine {
    @Override
    public void start() {
        System.out.println("DieselEngine:start()");
    }
}
