package com.tushar.creational.pattern.factory.abstractfactory;

public class BasicWheatBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("BasicWheatBurger:prepare()");
    }
}
