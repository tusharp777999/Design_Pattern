package com.tushar.creational.pattern.factory.abstractfactory;

public class BurgerTest {
    static void main() {
        MealFactory mealFactory = new KingBurger();
        Burger burger = mealFactory.createBurger("Basic");
        burger.prepare();
        GarlicBread garlicBread = mealFactory.createGarlicBread("Basic");
        garlicBread.prepare();

        MealFactory mealFactory1 = new SinghBurger();
        Burger burger1 = mealFactory1.createBurger("Basic");
        burger1.prepare();
        GarlicBread garlicBread1 = mealFactory.createGarlicBread("Basic");
        garlicBread1.prepare();
    }
}
