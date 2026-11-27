package com.tushar.creational.pattern.factory.abstractfactory;

public class PremiumBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("PremiumBurger:prepare()");
    }
}
