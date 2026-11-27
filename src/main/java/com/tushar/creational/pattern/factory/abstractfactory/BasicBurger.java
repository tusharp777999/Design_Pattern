package com.tushar.creational.pattern.factory.abstractfactory;

public class BasicBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("BasicBurger:prepare()");
    }
}
