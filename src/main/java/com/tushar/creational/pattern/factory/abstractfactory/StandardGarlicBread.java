package com.tushar.creational.pattern.factory.abstractfactory;

public class StandardGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("StandardGarlicBread:prepare()");
    }
}
