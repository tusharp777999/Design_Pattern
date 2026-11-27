package com.tushar.creational.pattern.factory.abstractfactory;

public class StandardWheatBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("StandardWheatBurger:prepare()");
    }
}
