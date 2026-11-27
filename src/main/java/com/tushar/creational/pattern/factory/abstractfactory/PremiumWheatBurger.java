package com.tushar.creational.pattern.factory.abstractfactory;

public class PremiumWheatBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("PremiumWheatBurger:prepare()");
    }
}
