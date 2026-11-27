package com.practice;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Singleton06_Test {
    static void main() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Singleton06_Basic singleton06Basic = Singleton06_Basic.getInstance();

        Class clazz = Class.forName("com.practice.Singleton06_Basic");
        Constructor constructor = clazz.getDeclaredConstructor();
        constructor.setAccessible(true);

        Singleton06_Basic singleton06Basic1 = (Singleton06_Basic)constructor.newInstance();
        System.out.println("singleton06Basic: " + singleton06Basic.hashCode());
        System.out.println("singleton06Basic1: " + singleton06Basic1.hashCode());
    }
}
