package com.tushar.creational.pattern.factory.factorymethod;

public class SinghBurgerFactory extends BurgerFactory{
    public Burger createBurger(String type) {
        if ("Basic".equalsIgnoreCase(type)) {
            return new BasicBurger();
        } else if ("Standard".equalsIgnoreCase(type)) {
            return new StandardBurger();
        } else if ("Premium".equalsIgnoreCase(type)) {
            return new PremiumBurger();
        } else {
            throw new IllegalArgumentException("Invalid Burger type.");
        }
    }
}
