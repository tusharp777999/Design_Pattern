package com.tushar.creational.pattern.builder.classicGOF;

public class LuxuryHouseBuilder implements HouseBuilder {

    House house = new House();

    @Override
    public void buildWalls() {
        house.walls = "Luxury Walls";
    }

    @Override
    public void buildRoof() {
        house.roof = "Luxury Roof";
    }

    @Override
    public void buildDoors() {
        house.doors = "Luxury Doors";
    }

    @Override
    public House getHouse() {
        return house;
    }
}
