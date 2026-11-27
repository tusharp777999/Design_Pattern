package com.tushar.creational.pattern.factory.abstractfactory;

public class BasicGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("BasicGarlicBread:prepare()");
    }
}
