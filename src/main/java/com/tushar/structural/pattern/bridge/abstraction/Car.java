package com.tushar.structural.pattern.bridge.abstraction;

import com.tushar.structural.pattern.bridge.implementation.Engine;

public abstract class Car {

    // Bridge: HAS-A relationship
    protected Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public abstract void drive();
}
