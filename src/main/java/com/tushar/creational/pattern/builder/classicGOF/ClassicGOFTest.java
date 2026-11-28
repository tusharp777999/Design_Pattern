package com.tushar.creational.pattern.builder.classicGOF;

public class ClassicGOFTest {
    static void main() {
        Director director = new Director();
        HouseBuilder houseBuilder = new LuxuryHouseBuilder();
        director.construct(houseBuilder);
        House house = houseBuilder.getHouse();
        house.show();
    }
}
