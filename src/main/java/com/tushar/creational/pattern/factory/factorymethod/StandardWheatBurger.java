package com.tushar.creational.pattern.factory.factorymethod;

public class StandardWheatBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("StandardWheatBurger:prepare()");
    }
}
