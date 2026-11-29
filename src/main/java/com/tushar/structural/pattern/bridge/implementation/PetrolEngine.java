package com.tushar.structural.pattern.bridge.implementation;

public class PetrolEngine implements Engine {
    @Override
    public void start() {
        System.out.println("PetrolEngine:start()");
    }
}
