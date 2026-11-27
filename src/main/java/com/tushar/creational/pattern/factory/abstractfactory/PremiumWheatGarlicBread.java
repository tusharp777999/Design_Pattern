package com.tushar.creational.pattern.factory.abstractfactory;

public class PremiumWheatGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("PremiumWheatGarlicBread:prepare()");
    }
}
