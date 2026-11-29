package com.tushar.structural.pattern.bridge.abstraction;

import com.tushar.structural.pattern.bridge.implementation.Engine;

public class Hatchback extends Car {

    public Hatchback(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {
        System.out.println("Hatchback is driving");
        engine.start();
    }
}
