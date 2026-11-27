package com.tushar.creational.pattern.factory.simplefactory;

public class PremiumBurger implements Burger{
    @Override
    public void prepare() {
        System.out.println("PremiumBurger:prepare()");
    }
}
