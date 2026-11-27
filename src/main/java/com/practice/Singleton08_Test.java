package com.practice;

import com.tushar.creational.pattern.singleton.Program02_Solution01_SingletonPattern;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;

public class Singleton08_Test {
    static void main() throws MalformedURLException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Program02_Solution01_SingletonPattern program02_Solution01_SingletonPattern = Program02_Solution01_SingletonPattern.getInstance();
        System.out.println("program02_Solution01_SingletonPattern: " + program02_Solution01_SingletonPattern.hashCode());

        File file = new File("/Users/tushar/Projects/Design_Pattern/src/main/java/com/tushar/creational/pattern/singleton/Design_Pattern-1.0-SNAPSHOT.jar");
        URL[] urls = {file.toURI().toURL()};
        URLClassLoader urlClassLoader = new URLClassLoader(urls, null);

        Class<?> clazz = urlClassLoader.loadClass("com.tushar.creational.pattern.singleton.Program02_Solution01_SingletonPattern");
        Method method = clazz.getMethod("getInstance", new Class[]{});
        Object obj = method.invoke(null);
        System.out.println("Obj: " + obj.hashCode());
    }
}
