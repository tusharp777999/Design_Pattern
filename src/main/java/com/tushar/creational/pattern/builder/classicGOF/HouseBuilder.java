package com.tushar.creational.pattern.builder.classicGOF;

public interface HouseBuilder {
    void buildWalls();
    void buildRoof();
    void buildDoors();
    House getHouse();
}
