package com.tushar.creational.pattern.factory.abstractfactory;

public interface MealFactory {
    Burger createBurger(String type);
    GarlicBread createGarlicBread(String type);
}
