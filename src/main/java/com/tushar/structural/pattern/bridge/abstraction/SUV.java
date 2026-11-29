package com.tushar.structural.pattern.bridge.abstraction;

import com.tushar.structural.pattern.bridge.implementation.Engine;

public class SUV extends Car {

    public SUV(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {
        System.out.println("SUV is driving");
        engine.start();
    }
}
