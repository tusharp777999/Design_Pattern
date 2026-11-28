package com.tushar.creational.pattern.builder.classicGOF;

public class Director {
    public void construct(HouseBuilder houseBuilder) {
        houseBuilder.buildWalls();
        houseBuilder.buildRoof();
        houseBuilder.buildDoors();
    }
}
