package com.tushar.creational.pattern.factory.abstractfactory;

public class PremiumGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("PremiumGarlicBread:prepare()");
    }
}
