package com.tushar.creational.pattern.factory.abstractfactory;

public class BasicWheatGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("BasicWheatGarlicBread:prepare()");
    }
}
