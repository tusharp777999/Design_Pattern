package com.tushar.creational.pattern.factory.factorymethod;

public class StandardBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("StandardBurger:prepare()");
    }
}
