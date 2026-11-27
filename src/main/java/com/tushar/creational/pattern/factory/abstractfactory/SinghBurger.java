package com.tushar.creational.pattern.factory.abstractfactory;

public class SinghBurger implements MealFactory {
    @Override
    public Burger createBurger(String type) {
        if ("Basic".equalsIgnoreCase(type)) {
            return new BasicBurger();
        } else if ("Standard".equalsIgnoreCase(type)) {
            return new StandardBurger();
        } else if ("Premium".equalsIgnoreCase(type)) {
            return new PremiumBurger();
        } else {
            throw new IllegalArgumentException("Invalid type.");
        }
    }

    @Override
    public GarlicBread createGarlicBread(String type) {
        if ("Basic".equalsIgnoreCase(type)) {
            return new BasicGarlicBread();
        } else if ("Standard".equalsIgnoreCase(type)) {
            return new StandardGarlicBread();
        } else if ("Premium".equalsIgnoreCase(type)) {
            return new PremiumGarlicBread();
        } else {
            throw new IllegalArgumentException("Invalid type.");
        }
    }
}
