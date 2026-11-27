package com.tushar.creational.pattern.factory.factorymethod;

public class BurgerTest {
    static void main() {
        BurgerFactory burgerFactory = new SinghBurgerFactory();
        Burger singhBurger = burgerFactory.createBurger("Basic");
        singhBurger.prepare();

        BurgerFactory burgerFactory1 = new KingBurgerFactory();
        Burger kingBurger = burgerFactory1.createBurger("Basic");
        kingBurger.prepare();
    }
}
