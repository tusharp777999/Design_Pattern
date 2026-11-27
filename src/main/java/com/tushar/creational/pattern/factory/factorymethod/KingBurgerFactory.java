package com.tushar.creational.pattern.factory.factorymethod;

public class KingBurgerFactory extends BurgerFactory {
    public Burger createBurger(String type) {
        if ("Basic".equalsIgnoreCase(type)) {
            return new BasicWheatBurger();
        } else if ("Standard".equalsIgnoreCase(type)) {
            return new StandardWheatBurger();
        } else if ("Premium".equalsIgnoreCase(type)) {
            return new PremiumWheatBurger();
        } else {
            throw new IllegalArgumentException("Invalid Burger type.");
        }
    }
}
