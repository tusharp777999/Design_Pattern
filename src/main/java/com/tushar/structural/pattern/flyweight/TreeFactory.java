package com.tushar.structural.pattern.flyweight;

import java.util.HashMap;
import java.util.Map;

public class TreeFactory {

    private static final Map<String, Tree> treeMap =
            new HashMap<>();

    public static Tree getTree(String name,
                               String color,
                               String texture) {

        String key = name + "-" + color + "-" + texture;

        if (!treeMap.containsKey(key)) {

            treeMap.put(
                    key,
                    new ConcreteTree(name, color, texture)
            );

            System.out.println("Creating new tree object");

        } else {

            System.out.println("Reusing existing tree object");
        }

        return treeMap.get(key);
    }
}
