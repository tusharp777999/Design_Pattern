package com.tushar.creational.pattern.factory.factorymethod;

public class BasicBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("BasicBurger:prepare()");
    }
}
