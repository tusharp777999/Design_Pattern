package com.tushar.structural.pattern.bridge;

import com.tushar.structural.pattern.bridge.abstraction.Car;
import com.tushar.structural.pattern.bridge.abstraction.Hatchback;
import com.tushar.structural.pattern.bridge.abstraction.SUV;
import com.tushar.structural.pattern.bridge.abstraction.Sedan;
import com.tushar.structural.pattern.bridge.implementation.DieselEngine;
import com.tushar.structural.pattern.bridge.implementation.ElectricEngine;
import com.tushar.structural.pattern.bridge.implementation.Engine;
import com.tushar.structural.pattern.bridge.implementation.PetrolEngine;

public class BridgeTest {
    static void main() {
        Engine petrolEngine = new PetrolEngine();
        Engine dieselEngine = new DieselEngine();
        Engine electricEngine = new ElectricEngine();

        Car hatchbackCar = new Hatchback(electricEngine);
        Car sedanCar = new Sedan(petrolEngine);
        Car suvCar = new SUV(dieselEngine);

        hatchbackCar.drive();
        sedanCar.drive();
        suvCar.drive();
    }
}
