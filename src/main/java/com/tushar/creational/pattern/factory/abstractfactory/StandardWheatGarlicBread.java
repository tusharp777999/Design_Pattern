package com.tushar.creational.pattern.factory.abstractfactory;

public class StandardWheatGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("BasicWheatGarlicBread:prepare()");
    }
}
