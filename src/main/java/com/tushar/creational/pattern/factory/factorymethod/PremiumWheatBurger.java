package com.tushar.creational.pattern.factory.factorymethod;

public class PremiumWheatBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("PremiumWheatBurger:prepare()");
    }
}
