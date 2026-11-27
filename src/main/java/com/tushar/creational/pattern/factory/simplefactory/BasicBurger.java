package com.tushar.creational.pattern.factory.simplefactory;

public class BasicBurger implements Burger{
    @Override
    public void prepare() {
        System.out.println("BasicBurger:prepare()");
    }
}
