package com.tushar.structural.pattern.flyweight;

public class ConcreteTree implements Tree {

    private String name;
    private String color;
    private String texture;

    public ConcreteTree(String name,
                        String color,
                        String texture) {

        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    @Override
    public void display(int x, int y) {

        System.out.println(
                "Tree: " + name +
                        ", Color: " + color +
                        ", Texture: " + texture +
                        ", Position: (" + x + "," + y + ")"
        );
    }
}
