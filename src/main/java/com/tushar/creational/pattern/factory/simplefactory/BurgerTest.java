package com.tushar.creational.pattern.factory.simplefactory;

public class BurgerTest {
    static void main() {
        BurgerFactory burgerFactory = new BurgerFactory();
        Burger burger = burgerFactory.createBurger("Basic");
        burger.prepare();
    }
}
