package com.tushar.creational.pattern.factory.abstractfactory;

public class KingBurger implements MealFactory {
    @Override
    public Burger createBurger(String type) {
        if ("Basic".equalsIgnoreCase(type)) {
            return new BasicWheatBurger();
        } else if ("Standard".equalsIgnoreCase(type)) {
            return new StandardWheatBurger();
        } else if ("Premium".equalsIgnoreCase(type)) {
            return new PremiumWheatBurger();
        } else {
            throw new IllegalArgumentException("Invalid type.");
        }
    }

    @Override
    public GarlicBread createGarlicBread(String type) {
        if ("Basic".equalsIgnoreCase(type)) {
            return new BasicWheatGarlicBread();
        } else if ("Standard".equalsIgnoreCase(type)) {
            return new StandardWheatGarlicBread();
        } else if ("Premium".equalsIgnoreCase(type)) {
            return new PremiumWheatGarlicBread();
        } else {
            throw new IllegalArgumentException("Invalid type.");
        }
    }
}
