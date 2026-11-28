package com.tushar.creational.pattern.builder.classicGOF;

public class House {
    String walls;
    String roof;
    String doors;

    public void show() {
        System.out.println("Walls: " + walls);
        System.out.println("Roof: " + roof);
        System.out.println("Doors: " + doors);
    }
}
