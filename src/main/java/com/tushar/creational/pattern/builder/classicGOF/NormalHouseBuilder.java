package com.tushar.creational.pattern.builder.classicGOF;

public class NormalHouseBuilder implements HouseBuilder {

    House house = new House();

    @Override
    public void buildWalls() {
        house.walls = "Normal Walls";
    }

    @Override
    public void buildRoof() {
        house.roof = "Normal Roof";
    }

    @Override
    public void buildDoors() {
        house.doors = "Normal Doors";
    }

    @Override
    public House getHouse() {
        return house;
    }
}
