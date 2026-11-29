package com.tushar.structural.pattern.bridge.abstraction;

import com.tushar.structural.pattern.bridge.implementation.Engine;

public class Sedan extends Car {

    public Sedan(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {
        System.out.println("Sedan is driving");
        engine.start();
    }
}

